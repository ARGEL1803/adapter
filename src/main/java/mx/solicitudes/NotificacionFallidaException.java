package mx.solicitudes;

public class NotificacionFallidaException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public NotificacionFallidaException(String mensaje) { super(mensaje); }
}
