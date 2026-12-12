# Flujo Agéntico de Desarrollo

## Objetivo y Entradas del Flujo

- **Objetivo:** Implementar en Java 17 el patrón Adapter para integrar una pasarela SMS heredada, con interfaz incompatible, en el sistema de atención y seguimiento de solicitudes.
- **Entradas:** Caso de uso y criterios de aceptación de Adapter; proyecto personal: sistema de atención y seguimiento de solicitudes.

## Pasos, Agentes, Herramientas y Artefactos Generados

| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Pasarela SMS heredada con otra firma, otras unidades y códigos de error en lugar de excepciones |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | Interfaz objetivo, adaptador por composición con traducción de teléfono, texto, prioridad y errores |
| 3. Modelado UML | Modelador UML | Generador SVG | `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg` |
| 4. Implementación | Implementador | JDK (javac / java) | 7 archivos en `src/main/java/mx/solicitudes/` |
| 5. Verificación y QA | Agente de Pruebas | JVM | `PruebasAdapter.java`, `docs/salida_ejecucion.txt`, `docs/salida_pruebas.txt` |
| 6. Documentación | Documentador | Markdown + Python (PDF) | `README.md`, `docs/flujo_agentico.md`, `docs/infografia_patron.pdf` |

## Validación Humana del Flujo de Trabajo Asistido

- [ ] Compilé con javac en JDK 17+ y ejecuté Aplicacion y PruebasAdapter sin errores.
- [ ] Verifiqué los datos traducidos que llegan a la pasarela, el recorte del texto, la traducción de códigos de error y la independencia del cliente.
- [ ] Revisé que los UML (solo .svg en docs/uml/) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
