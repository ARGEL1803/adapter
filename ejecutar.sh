#!/bin/bash
# Compila, ejecuta la demostración y las pruebas (requiere JDK 17+)
set -e
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasAdapter.java
java -Dfile.encoding=UTF-8 -cp salida mx.solicitudes.Aplicacion
java -Dfile.encoding=UTF-8 -cp salida mx.solicitudes.PruebasAdapter
