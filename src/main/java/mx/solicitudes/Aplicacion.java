package mx.solicitudes;

/** Demostración: el cliente usa la interfaz objetivo; la pasarela legada recibe los datos traducidos. */
public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== Notificación de solicitudes — Demostración Adapter ===");
        PasarelaSmsLegada pasarela = new PasarelaSmsLegada();
        ServicioSolicitudes servicio = new ServicioSolicitudes(new AdaptadorSmsNotificador(pasarela));

        System.out.println("\n--- 1. Cliente notifica por la interfaz objetivo (teléfono de 10 dígitos con guiones) ---");
        Solicitud normal = new Solicitud("S-101", "Ana Torres", "771-555-0142", false);
        servicio.cambiarEstado(normal, "EN_REVISION");
        System.out.println("Cliente llamó a NotificadorSolicitudes.notificar() para " + normal.folio());

        System.out.println("\n--- 2. Solicitud urgente (la prioridad se traduce a 1) ---");
        Solicitud urgente = new Solicitud("S-102", "Luis Pérez", "(771) 555 0199", true);
        servicio.cambiarEstado(urgente, "RESUELTA");
        System.out.println("Cliente llamó a NotificadorSolicitudes.notificar() para " + urgente.folio());

        System.out.println("\n--- 3. Mensaje largo (el adaptador recorta a 60 caracteres) ---");
        servicio.cambiarEstado(new Solicitud("S-103", "Marta Ruiz", "7715550123", false),
                "EN_REVISION_POR_EL_AREA_JURIDICA_PENDIENTE_DE_DOCUMENTOS_COMPLEMENTARIOS");
        System.out.println("Cliente llamó a NotificadorSolicitudes.notificar() para S-103");

        System.out.println("\n--- 4. Datos que llegaron al componente existente ---");
        pasarela.registroDeEnvios().forEach(r -> System.out.println("  " + r));

        System.out.println("\n--- 5. Error de la pasarela traducido a excepción (teléfono inválido) ---");
        try {
            servicio.cambiarEstado(new Solicitud("S-104", "Pedro", "123", false), "EN_REVISION");
        } catch (NotificacionFallidaException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}
