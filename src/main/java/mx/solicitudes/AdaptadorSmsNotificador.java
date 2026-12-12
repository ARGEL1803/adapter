package mx.solicitudes;

/**
 * ADAPTADOR. Implementa la interfaz objetivo y delega en la pasarela legada traduciendo:
 *  - Solicitud + mensaje  -> teléfono internacional + texto de máximo 60 caracteres
 *  - urgente (boolean)    -> prioridad numérica (1 urgente, 3 normal)
 *  - código de retorno    -> excepción NotificacionFallidaException
 */
public class AdaptadorSmsNotificador implements NotificadorSolicitudes {
    private static final int MAX_TEXTO = 60;
    private final PasarelaSmsLegada pasarela;

    public AdaptadorSmsNotificador(PasarelaSmsLegada pasarela) { this.pasarela = pasarela; }

    @Override
    public void notificar(Solicitud solicitud, String mensaje) {
        String telefono = normalizarTelefono(solicitud.telefono());
        String texto = recortar("[" + solicitud.folio() + "] " + mensaje);
        int prioridad = solicitud.urgente() ? 1 : 3;
        int codigo = pasarela.enviarSms(telefono, texto, prioridad);
        if (codigo != 0) {
            throw new NotificacionFallidaException("La pasarela rechazó el envío (código " + codigo + ": "
                    + significado(codigo) + ")");
        }
    }

    private String normalizarTelefono(String telefono) {
        String digitos = telefono == null ? "" : telefono.replaceAll("[^0-9]", "");
        return digitos.length() == 10 ? "+52" + digitos : "+" + digitos;
    }

    private String recortar(String texto) {
        return texto.length() <= MAX_TEXTO ? texto : texto.substring(0, MAX_TEXTO - 3) + "...";
    }

    private String significado(int codigo) {
        return switch (codigo) {
            case 2 -> "número de teléfono inválido";
            case 3 -> "texto vacío o demasiado largo";
            case 4 -> "prioridad fuera de rango";
            default -> "error desconocido";
        };
    }
}
