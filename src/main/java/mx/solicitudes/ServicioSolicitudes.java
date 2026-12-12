package mx.solicitudes;

/** CLIENTE. Depende solo de la interfaz objetivo; no sabe que detrás hay una pasarela SMS heredada. */
public class ServicioSolicitudes {
    private final NotificadorSolicitudes notificador;

    public ServicioSolicitudes(NotificadorSolicitudes notificador) { this.notificador = notificador; }

    public void cambiarEstado(Solicitud solicitud, String nuevoEstado) {
        notificador.notificar(solicitud, "Su solicitud cambió a " + nuevoEstado);
    }
}
