package mx.solicitudes;

import java.util.ArrayList;
import java.util.List;

/** Pruebas de comprobación del Adapter (sin dependencias externas). */
public class PruebasAdapter {
    public static void main(String[] args) {
        probarTraduccionDeTelefonoTextoYPrioridad();
        probarRecorteDeTexto();
        probarCodigosDeErrorSeTraducenAExcepciones();
        probarClienteDependeSoloDeLaInterfazObjetivo();
        System.out.println("OK: Todas las pruebas de Adapter pasaron correctamente.");
    }

    private static void probarTraduccionDeTelefonoTextoYPrioridad() {
        PasarelaSmsLegada p = new PasarelaSmsLegada();
        NotificadorSolicitudes n = new AdaptadorSmsNotificador(p);
        n.notificar(new Solicitud("S-1", "Ana", "771-555-0142", false), "Hola");
        n.notificar(new Solicitud("S-2", "Luis", "+52 771 555 0199", true), "Urgente");
        comprobar(p.registroDeEnvios().get(0).equals("SMS a +527715550142 | prioridad 3 | \"[S-1] Hola\""),
                "Traducción normal incorrecta: " + p.registroDeEnvios().get(0));
        comprobar(p.registroDeEnvios().get(1).equals("SMS a +527715550199 | prioridad 1 | \"[S-2] Urgente\""),
                "Traducción urgente incorrecta: " + p.registroDeEnvios().get(1));
    }

    private static void probarRecorteDeTexto() {
        PasarelaSmsLegada p = new PasarelaSmsLegada();
        new AdaptadorSmsNotificador(p).notificar(new Solicitud("S-1", "Ana", "7715550142", false), "x".repeat(200));
        String registro = p.registroDeEnvios().get(0);
        String texto = registro.substring(registro.indexOf('"') + 1, registro.lastIndexOf('"'));
        comprobar(texto.length() == 60 && texto.endsWith("..."), "El texto debió recortarse a 60: " + texto.length());
    }

    private static void probarCodigosDeErrorSeTraducenAExcepciones() {
        PasarelaSmsLegada p = new PasarelaSmsLegada();
        NotificadorSolicitudes n = new AdaptadorSmsNotificador(p);
        boolean fallo = false;
        try { n.notificar(new Solicitud("S-1", "Ana", "123", false), "Hola"); }
        catch (NotificacionFallidaException e) { fallo = e.getMessage().contains("código 2"); }
        comprobar(fallo, "El código 2 debió convertirse en excepción");
        comprobar(p.registroDeEnvios().isEmpty(), "No debió registrarse un envío fallido");
    }

    private static void probarClienteDependeSoloDeLaInterfazObjetivo() {
        List<String> capturado = new ArrayList<>();
        NotificadorSolicitudes falso = (s, m) -> capturado.add(s.folio() + ":" + m);
        new ServicioSolicitudes(falso).cambiarEstado(new Solicitud("S-9", "Ana", "0", false), "RESUELTA");
        comprobar(capturado.equals(List.of("S-9:Su solicitud cambió a RESUELTA")),
                "El cliente debe funcionar con cualquier implementación del objetivo");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}
