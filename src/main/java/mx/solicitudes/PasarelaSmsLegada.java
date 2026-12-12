package mx.solicitudes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * COMPONENTE EXISTENTE (Adaptee) con interfaz incompatible. Simula una pasarela SMS heredada que NO
 * se modifica: exige teléfono internacional con '+', texto de máximo 60 caracteres, prioridad 1 a 3
 * (1 = máxima) y responde con un código entero (0 = éxito) en lugar de lanzar excepciones.
 */
public class PasarelaSmsLegada {
    private final List<String> registro = new ArrayList<>();

    public int enviarSms(String numeroTelefono, String texto, int prioridad) {
        if (numeroTelefono == null || !numeroTelefono.startsWith("+") || numeroTelefono.length() < 12) return 2;
        if (texto == null || texto.isEmpty() || texto.length() > 60) return 3;
        if (prioridad < 1 || prioridad > 3) return 4;
        registro.add("SMS a " + numeroTelefono + " | prioridad " + prioridad + " | \"" + texto + "\"");
        return 0;
    }

    public List<String> registroDeEnvios() { return Collections.unmodifiableList(registro); }
}
