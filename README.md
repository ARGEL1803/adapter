# Adapter: Notificación de Solicitudes

- **Autor:** Eduardo Angel Nicolas Pelcastre
- **Asignatura:** Patrones de Diseño / Ingeniería de Software
- **Patrón evaluado:** Adapter (Adaptador de objetos)
- **Caso de uso:** Integrar una pasarela SMS heredada con interfaz incompatible para notificar el estado de una solicitud
- **Fecha:** Diciembre de 2026

## Problema y Caso de Uso

El Sistema de Atención y Seguimiento de Solicitudes quiere avisar al solicitante cuando cambia el estado de su trámite. Ya existe una pasarela SMS heredada, `PasarelaSmsLegada`, que no se puede modificar y cuya interfaz es incompatible con la que necesita el sistema.

**Incompatibilidad:** el sistema habla en términos de `Solicitud` y mensajes; la pasarela exige teléfono internacional con `+`, texto de máximo 60 caracteres, prioridad numérica (1 a 3) y responde con códigos de retorno en vez de excepciones.

**Caso de uso implementado:** el cliente (`ServicioSolicitudes`) usa la interfaz objetivo `NotificadorSolicitudes`. `AdaptadorSmsNotificador` la implementa, traduce la solicitud y delega en la pasarela legada sin modificarla.

## Patrón Aplicado: Adapter

- **Patrón aplicado:** Adapter (de objetos, por composición). Convierte la interfaz de una clase existente en la que espera el cliente.
- **Interfaz objetivo:** `NotificadorSolicitudes.notificar(Solicitud, String)`.
- **Componente existente (adaptee):** `PasarelaSmsLegada.enviarSms(String, String, int) : int`, sin cambios.
- **Traducción:** teléfono con formato libre → `+52` + 10 dígitos; `folio` + mensaje → texto recortado a 60 caracteres; `urgente` (boolean) → prioridad 1 o 3; código de retorno ≠ 0 → `NotificacionFallidaException`.
- **Cliente desacoplado:** `ServicioSolicitudes` solo conoce la interfaz objetivo; en pruebas se reemplaza por un notificador falso.

### Roles del patrón

| Rol | Clase |
|---|---|
| Cliente | `ServicioSolicitudes` |
| Interfaz objetivo (Target) | `NotificadorSolicitudes` |
| Adaptador | `AdaptadorSmsNotificador` |
| Componente existente (Adaptee / proveedor) | `PasarelaSmsLegada` |
| Datos del cliente | `Solicitud` |
| Error traducido | `NotificacionFallidaException` |

### Ventajas y limitaciones

- **Ventaja:** Reutiliza un componente existente sin modificarlo.
- **Ventaja:** El cliente depende de una interfaz estable.
- **Ventaja:** La traducción queda en un solo lugar.
- **Ventaja:** Se puede cambiar de proveedor escribiendo otro adaptador.
- **Limitación:** Agrega una capa y una clase más.
- **Limitación:** La traducción puede perder información (por ejemplo, texto recortado).
- **Limitación:** Si las interfaces son muy distintas el adaptador se vuelve complejo.
- **Limitación:** Los errores del proveedor deben mapearse con cuidado.

## Incompatibilidad Resuelta

| Aspecto | Interfaz objetivo (lo que el cliente necesita) | Componente existente (lo que ofrece) |
|---|---|---|
| Operación | `notificar(Solicitud, String)` | `enviarSms(String, String, int)` |
| Destinatario | Teléfono con cualquier formato dentro de `Solicitud` | Cadena que empieza con `+` y mínimo 12 caracteres |
| Contenido | Mensaje libre + folio | Texto de 1 a 60 caracteres |
| Urgencia | `urgente` (boolean) | Prioridad entera de 1 a 3 |
| Errores | Excepciones | Códigos de retorno (0 = éxito) |

## Responsabilidades del Cliente, el Adaptador y el Proveedor

| Participante | Responsabilidad |
|---|---|
| Cliente (`ServicioSolicitudes`) | Decidir cuándo notificar y con qué mensaje; usar solo la interfaz objetivo |
| Adaptador (`AdaptadorSmsNotificador`) | Implementar la interfaz objetivo, traducir teléfono, texto, prioridad y errores, y delegar en el proveedor |
| Proveedor (`PasarelaSmsLegada`) | Enviar el SMS con sus propias reglas; no conoce al adaptador ni al cliente |

## Principal Limitación de Agregar una Capa de Adaptación

- **Pérdida o distorsión de información:** al recortar el texto a 60 caracteres o reducir `urgente` a una prioridad, el adaptador pierde matices que el proveedor no puede representar.
- **Capa que mantener:** si cambia la interfaz del proveedor o la del objetivo hay que actualizar el adaptador; y un error de traducción es difícil de ver desde el cliente.
- **Límite del adaptador:** solo convierte interfaces; no arregla un proveedor con un comportamiento inadecuado (por ejemplo, sin garantías de entrega).
- **Costo de una clase más:** vale la pena cuando el componente existente no puede cambiarse o es compartido; si se puede modificar o reemplazar, puede ser más simple hacerlo directamente.

## Cumplimiento de los Criterios de Aceptación

| Criterio de aceptación | Dónde se cumple |
|---|---|
| El cliente usa una interfaz objetivo común y no depende de la clase incompatible | `ServicioSolicitudes` usa `NotificadorSolicitudes`; prueba `probarClienteDependeSoloDeLaInterfazObjetivo` |
| El adaptador implementa la interfaz, contiene el componente existente y traduce parámetros | `AdaptadorSmsNotificador`; prueba `probarTraduccionDeTelefonoTextoYPrioridad` |
| La ejecución demuestra que la operación traducida llega al componente con los datos esperados | Paso 4 de `Aplicacion` (registro de la pasarela) |
| README: incompatibilidad, responsabilidades y limitación | Secciones de este documento |

## Estructura de Carpetas del Repositorio

```
Adapter-NotificadorSolicitudes/
├── docs/
│   ├── uml/
│   │   ├── diagrama_clases.svg
│   │   └── diagrama_secuencia.svg
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   └── salida_pruebas.txt
├── src/
│   ├── main/
│   │   └── java/
│   │       └── mx/
│   │           └── solicitudes/
│   │               ├── AdaptadorSmsNotificador.java
│   │               ├── Aplicacion.java
│   │               ├── NotificacionFallidaException.java
│   │               ├── NotificadorSolicitudes.java
│   │               ├── PasarelaSmsLegada.java
│   │               ├── ServicioSolicitudes.java
│   │               └── Solicitud.java
│   └── test/
│       └── java/
│           └── mx/
│               └── solicitudes/
│                   └── PruebasAdapter.java
├── .gitignore
├── Documentacion_Adapter-NotificadorSolicitudes.pdf
├── ejecutar.sh
└── README.md
```

## Requisitos e Instrucciones de Ejecución

- **Requisitos:** Java JDK 17 o superior y una terminal de comandos (bash, zsh, PowerShell o CMD). No se usan librerías externas.
- También puede ejecutarse todo con `./ejecutar.sh` (Linux/macOS/Git Bash).

```
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasAdapter.java
java -cp salida mx.solicitudes.PruebasAdapter
```

En Windows (PowerShell), si los acentos se ven mal, ejecute `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp salida mx.solicitudes.Aplicacion`. La evidencia de una ejecución real está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.
