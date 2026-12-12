package mx.solicitudes;

/** INTERFAZ OBJETIVO (Target): lo que el cliente necesita y entiende. */
public interface NotificadorSolicitudes {
    void notificar(Solicitud solicitud, String mensaje);
}
