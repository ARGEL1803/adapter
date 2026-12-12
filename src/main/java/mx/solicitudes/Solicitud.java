package mx.solicitudes;

/** Solicitud del sistema de atención. El teléfono puede venir con o sin formato. */
public record Solicitud(String folio, String solicitante, String telefono, boolean urgente) { }
