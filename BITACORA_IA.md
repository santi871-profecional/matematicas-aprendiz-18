
# Bitácora de uso de IA

Aprendiz: 18
Nombre: Santiago Castro
Servicio: Números romanos
Simulador: Medidor de rutas de domicilios

## 1. Reglas del contrato del servicio

### Convertir decimal a romano

- Método POST.
- Ruta: /api/romanos/a-romano.
- El número debe ser entero y estar entre 1 y 3999.
- El resultado debe estar en números romanos y en mayúsculas.
- Se debe utilizar la forma canónica, por ejemplo, IV en lugar de IIII.
- Si el número está fuera del rango, devuelve FUERA_DE_RANGO.
- Si faltan datos o tienen un tipo incorrecto, devuelve SOLICITUD_INVALIDA.

### Convertir romano a decimal

- Método POST.
- Ruta: /api/romanos/a-decimal.
- El número romano debe estar escrito en mayúsculas.
- No se permiten valores como IIII, VV, IC o XM.
- Si el romano es incorrecto o está vacío, devuelve ROMANO_INVALIDO.
- Si faltan datos o tienen un tipo incorrecto, devuelve SOLICITUD_INVALIDA.

### Reglas generales

- Utilizar Java 17 y Spring Boot 3.
- El servicio funciona en el puerto 8080.
- Las solicitudes y respuestas utilizan JSON.
- Las operaciones exitosas devuelven HTTP 200.
- Los errores devuelven HTTP 400 con código y mensaje.
- No agregar campos diferentes a los definidos en el contrato.

## 2. Reglas del contrato del simulador

Pendiente.

## 3. Prompts usados

Herramienta: ChatGPT.

## 4. Errores o excesos de la IA y cómo los detecté

Se identificó una contradicción en la nota NT-18 del contrato.
No se aceptará IIII como válido ni se agregará el campo
compatibilidad, porque contradicen las reglas y el esquema
de respuesta Durante las pruebas automatizadas encontré que Jackson
convertía automáticamente los números en texto.

Al enviar {"romano":123}, el servicio devolvía
ROMANO_INVALIDO en lugar de SOLICITUD_INVALIDA.

Para solucionar el problema creé JacksonConfig.java,
impidiendo la conversión automática de estos datos.

Después de la corrección, las 33 pruebas pasaron
correctamente.

## 5. Pruebas y errores introducidos a propósito

Se realizaron 32 pruebas automatizadas con JUnit 5
y MockMvc, además de la prueba inicial del proyecto.

Para comprobar que las pruebas detectaban errores,
modifiqué temporalmente el límite máximo de 3999
a 3998 en RomanoService.java.

La prueba convertirDecimalARomano detectó el error,
porque esperaba una respuesta HTTP 200 al ingresar
3999, pero recibió HTTP 400.

Resultado con el error intencional:
- Pruebas ejecutadas: 33.
- Fallos: 1.
- BUILD FAILURE.

Después restauré el límite original de 3999 y
ejecuté nuevamente las pruebas.

Resultado final:
- Pruebas ejecutadas: 33.
- Fallos: 0.
- Errores: 0.
- BUILD SUCCESS.

## 6. Integración con el compañero

Pendiente.

## 7. Reflexión

## Desarrollo del simulador 19 – Medidor de rutas
## Integración real con el aprendiz 19

**Fecha:** 4 de diciembre de 2026.

**Servicio consumido:** Servicio 19 – Geometría analítica.

**Dirección del proveedor:** http://172.20.10.3:8080

**Dirección del simulador:** http://localhost:8081/api/simulador/ruta

### Problemas encontrados durante la integración

Inicialmente se presentó un conflicto porque el puerto 8081 estaba ocupado por una ejecución anterior del simulador. Se identificó el proceso mediante el comando netstat y se detuvo para liberar el puerto.

Posteriormente, se presentó un error 503 al intentar establecer la comunicación con la dirección IP 172.26.112.1.

Se verificó nuevamente la dirección IPv4 del compañero y se utilizó la dirección correcta, 172.20.10.3.

### Resultado de la integración

Se realizó una petición POST desde Postman utilizando los siguientes puntos:

- Punto 1: (0, 0).
- Punto 2: (3, 4).
- Punto 3: (3, 10).

Resultados obtenidos:

- Estado HTTP: 200 OK.
- Distancia total: 11.0000.
- Tramo más largo: 2.
- Tiempo de respuesta: 840 ms.

La integración fue exitosa y se obtuvo una captura de pantalla como evidencia.

## Verificación de Java 17

Se configuraron las variables JAVA_HOME y PATH en la terminal para utilizar Java Temurin 17.0.21.1.

Se ejecutaron nuevamente las pruebas automatizadas del simulador y se obtuvieron nueve pruebas exitosas, cero fallos, cero errores y BUILD SUCCESS.

## Conclusión final

Durante el desarrollo de esta actividad aprendí a construir servicios REST, consumir servicios externos, manejar errores, realizar pruebas automatizadas y trabajar con repositorios de GitHub.

La inteligencia artificial fue una herramienta de apoyo durante la programación, pero fue necesario revisar, corregir y comprobar el código mediante pruebas.

Finalmente, se logró realizar la integración con el servicio real del compañero, obteniendo los resultados esperados.
