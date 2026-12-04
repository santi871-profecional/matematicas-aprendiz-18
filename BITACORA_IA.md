# Bitácora de uso de IA

**Aprendiz:** 18  
**Nombre:** Santiago Castro Castaño  
**Servicio:** 18 – Números romanos  
**Simulador:** 19 – Medidor de rutas de domicilios  
**Herramienta de IA:** ChatGPT  
**Repositorio:** https://github.com/santi871-profecional/matematicas-aprendiz-18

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
- No se permiten valores incorrectos como IIII, VV, IC o XM.
- Si el romano es incorrecto o está vacío, devuelve ROMANO_INVALIDO.
- Si faltan datos o tienen un tipo incorrecto, devuelve SOLICITUD_INVALIDA.

### Reglas generales

- Utilizar Java 17, Maven y Spring Boot 3.
- El servicio funciona en el puerto 8080.
- Las solicitudes y respuestas utilizan JSON.
- Las operaciones exitosas devuelven HTTP 200.
- Los errores devuelven HTTP 400 con código y mensaje.
- No agregar campos que no estén definidos en el contrato.

## 2. Reglas del contrato del simulador

El simulador permite calcular la distancia total de una ruta de domicilios consumiendo el servicio de geometría analítica del aprendiz 19.

- Método POST.
- Ruta: /api/simulador/ruta.
- El simulador funciona en el puerto 8081.
- La ruta debe contener entre 2 y 30 puntos.
- Cada punto debe tener sus coordenadas X y Y.
- Las distancias entre puntos consecutivos se solicitan al servicio externo.
- La distancia total corresponde a la suma de todos los tramos.
- Se debe identificar el tramo más largo.
- En caso de empate se selecciona el primer tramo.
- Los cálculos decimales utilizan BigDecimal.
- La dirección del proveedor es configurable mediante proveedor.url.
- Se configuró un tiempo de espera de conexión y lectura de 2 segundos.
- Una solicitud válida devuelve HTTP 200.
- Una solicitud inválida devuelve HTTP 400 con SOLICITUD_INVALIDA, sin llamar al proveedor.
- Si el proveedor responde 400, el simulador devuelve HTTP 422 con DATOS_RECHAZADOS.
- Si el proveedor no responde o presenta un error 5xx, se devuelve HTTP 503 con PROVEEDOR_NO_DISPONIBLE.

## 3. Prompts usados

Herramienta utilizada: ChatGPT.

Los siguientes prompts son reconstrucciones de las solicitudes realizadas durante el desarrollo.

### Prompt 1. Desarrollo del servicio de números romanos

**Rol:** Desarrollador Java con experiencia en Spring Boot y API REST.

**Tarea:** Implementar las operaciones de conversión de números decimales a romanos y de romanos a decimales.

**Contexto:** Proyecto Maven con Java 17, Spring Boot 3 y las reglas del contrato del servicio 18.

**Ejemplos:** Convertir 2024 en MMXXIV y MCMXCIV en 1994.

**Restricciones:** Aceptar únicamente valores válidos, respetar el rango de 1 a 3999 y no agregar campos diferentes a los del contrato.

**Formato:** Código separado por clases, incluyendo DTO, servicio, controlador y manejo de excepciones.

**Qué acepté:** La organización del proyecto y la lógica de conversión.

**Qué rechacé:** Aceptar IIII como número romano válido y agregar el campo compatibilidad, porque contradicen las reglas y el esquema de respuesta.

### Prompt 2. Pruebas del servicio

**Rol:** Desarrollador Java con conocimientos en pruebas automatizadas.

**Tarea:** Crear pruebas para verificar las reglas del servicio de números romanos.

**Contexto:** Servicio REST desarrollado con Spring Boot.

**Ejemplos:** Probar números válidos, límites del rango, números romanos incorrectos y tipos de datos inválidos.

**Restricciones:** Utilizar JUnit 5 y MockMvc, sin modificar las reglas para que las pruebas pasen.

**Formato:** Clase de pruebas Java con casos identificados.

**Qué acepté:** Las pruebas de conversiones, validaciones y errores.

**Qué corregí:** La conversión automática de números a texto realizada por Jackson.

### Prompt 3. Desarrollo del simulador de rutas

**Rol:** Desarrollador Java con experiencia en consumo de servicios REST.

**Tarea:** Implementar un simulador que calcule la distancia total y determine el tramo más largo utilizando un proveedor externo.

**Contexto:** Java 17, Spring Boot 3, Maven y servicio de geometría analítica del aprendiz 19.

**Ejemplos:** Una ruta con distancias de 5 y 6 debe devolver una distancia total de 11 y el tramo más largo número 2.

**Restricciones:** Utilizar RestClient, BigDecimal, dirección configurable, tiempo de espera de 2 segundos y manejo de respuestas 200, 400, 422 y 503.

**Formato:** Código separado en DTO, cliente, configuración, servicio, controlador y excepciones.

**Qué acepté:** La separación de responsabilidades y el consumo del servicio externo.

**Qué mantuve como restricción:** No realizar el cálculo geométrico directamente en el simulador ni dejar fija la dirección del compañero en el código Java.

### Prompt 4. Proveedor simulado

**Rol:** Desarrollador Java con conocimientos en integración de servicios.

**Tarea:** Crear un proveedor temporal para probar el simulador de rutas.

**Contexto:** Proyecto Spring Boot independiente del repositorio principal.

**Ejemplos:** El endpoint de distancia devuelve un valor fijo de 5.0.

**Restricciones:** Utilizar el puerto 8090 y no realizar cálculos reales.

**Formato:** Controlador REST y archivo de configuración.

**Qué acepté:** Las respuestas fijas para realizar pruebas locales.

**Qué descarté:** Utilizar el proveedor simulado como sustituto de la integración real o incluirlo en la entrega.

### Prompt 5. Pruebas automatizadas del simulador

**Rol:** Desarrollador Java especializado en pruebas de API REST.

**Tarea:** Crear pruebas automatizadas para verificar el comportamiento del simulador.

**Contexto:** Simulador desarrollado con Spring Boot, RestClient y un proveedor externo.

**Ejemplos:** Ruta válida, empate entre tramos, solicitud inválida, rechazo del proveedor y proveedor no disponible.

**Restricciones:** Utilizar JUnit 5, MockMvc y MockRestServiceServer, sin depender del servicio real del compañero.

**Formato:** Clase RutaControllerTest.java.

**Qué acepté:** Las ocho pruebas propuestas.

**Qué corregí:** El conflicto entre las importaciones del método jsonPath.

## 4. Errores o excesos de la IA y cómo los detecté

### Contradicción en el contrato

Se identificó una contradicción en la nota NT-18. No se aceptó IIII como válido ni se agregó el campo compatibilidad, porque contradicen las reglas y el esquema de respuesta.

### Conversión incorrecta de datos JSON

Durante las pruebas encontré que Jackson convertía automáticamente los números en texto.

Al enviar un valor numérico en el campo romano, el servicio devolvía ROMANO_INVALIDO en lugar de SOLICITUD_INVALIDA.

Para solucionarlo se creó JacksonConfig.java, impidiendo esa conversión automática.

Después de la corrección, las 33 pruebas del servicio pasaron correctamente.

### Error en las importaciones del simulador

Al ejecutar las pruebas automatizadas del simulador aparecieron 20 errores de compilación.

El problema era que MockRestRequestMatchers y MockMvcResultMatchers contenían el método jsonPath, lo cual generaba una ambigüedad.

La solución fue reemplazar la importación general de MockRestRequestMatchers por las importaciones específicas requestTo y method.

Después de la corrección, las nueve pruebas pasaron correctamente.

## 5. Pruebas y errores introducidos a propósito

### Pruebas manuales del servicio

| Caso | Estado obtenido |
|---|---|
| Decimal a romano | 200 |
| Romano a decimal | 200 |
| Número fuera del rango | 400 |
| Romano inválido | 400 |
| Solicitud inválida | 400 |

### Pruebas automatizadas del servicio

Se realizaron 32 pruebas con JUnit 5 y MockMvc, además de la prueba inicial del proyecto.

Para comprobar que las pruebas detectaban errores, modifiqué temporalmente el límite máximo de 3999 a 3998 en RomanoService.java.

La prueba convertirDecimalARomano detectó el error porque esperaba una respuesta HTTP 200 al ingresar 3999, pero recibió HTTP 400.

Resultado con el error intencional:

- Pruebas ejecutadas: 33.
- Fallos: 1.
- BUILD FAILURE.

Después restauré el límite original de 3999.

Resultado final:

- Pruebas ejecutadas: 33.
- Fallos: 0.
- Errores: 0.
- BUILD SUCCESS.

### Pruebas manuales del simulador

| Caso | Estado esperado | Estado obtenido |
|---|---|---|
| Ruta válida | 200 | 200 |
| Solicitud inválida | 400 | 400 |
| Datos rechazados | 422 | 422 |
| Proveedor no disponible | 503 | 503 |

Las pruebas se realizaron utilizando un proveedor simulado independiente en el puerto 8090.

### Pruebas automatizadas del simulador

| Método de prueba | Resultado |
|---|---|
| calcularRutaValida | Exitoso |
| calcularVariosTramos | Exitoso |
| seleccionarPrimerTramoEnEmpate | Exitoso |
| rechazarRutaInvalida | Exitoso |
| rechazarCoordenadaFaltante | Exitoso |
| manejarDatosRechazados | Exitoso |
| manejarProveedorNoDisponible | Exitoso |
| manejarTimeout | Exitoso |

### Error intencional del simulador

Modifiqué temporalmente la condición compareTo de RutaService.java, cambiando el operador mayor que (>) por mayor o igual que (>=).

Esto provocó que, cuando dos tramos tenían la misma distancia, se seleccionara el último en lugar del primero.

La prueba seleccionarPrimerTramoEnEmpate detectó el error.

- Valor esperado: 1.
- Valor obtenido: 2.
- Pruebas ejecutadas: 9.
- Fallos: 1.
- BUILD FAILURE.

Después restauré la condición original y ejecuté mvnw.cmd clean test.

Resultado final:

- Pruebas ejecutadas: 9.
- Fallos: 0.
- Errores: 0.
- BUILD SUCCESS.

### Verificación de Java 17

Se configuraron las variables JAVA_HOME y PATH en la terminal para utilizar Java Temurin 17.0.21.1.

Se ejecutaron nuevamente las pruebas del simulador y se obtuvieron nueve pruebas exitosas, cero fallos y cero errores.

### Registro de commits principales

| Commit | Descripción |
|---|---|
| 446a335 | Implementación del servicio de números romanos |
| ff01134 | Corrección de validaciones JSON |
| cf7d863 | Pruebas del servicio de números romanos |
| b6054c2 | Implementación del simulador de rutas |
| 1e4c14e | Pruebas del simulador |
| 7c46949 | Documentación de pruebas y correcciones |
| 8f45954 | Registro de integración real y Java 17 |

## 6. Integración con el compañero

**Fecha:** 4 de diciembre de 2026.

**Compañero proveedor:** Aprendiz 19.

**Servicio consumido:** Geometría analítica.

**Dirección del proveedor:** http://172.20.10.3:8080

**Dirección del simulador:** http://localhost:8081/api/simulador/ruta

### Problemas encontrados

Inicialmente se presentó un conflicto porque el puerto 8081 estaba ocupado por una ejecución anterior del simulador.

Identifiqué el proceso mediante netstat y lo detuve para liberar el puerto.

Posteriormente se presentó un error 503 al intentar conectarme con la dirección 172.26.112.1.

Mi compañero verificó nuevamente su dirección IPv4 y configuré el simulador para utilizar 172.20.10.3.

No fue necesario modificar el código ni cambiar el contrato.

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
- Integración exitosa: Sí.

Se obtuvo una captura de pantalla como evidencia del funcionamiento con el servicio real del compañero.

## 7. Reflexión

Durante esta actividad aprendí a crear servicios REST, consumir servicios externos, manejar errores, realizar pruebas automatizadas y utilizar GitHub para guardar los avances de un proyecto.

La inteligencia artificial me ayudó a desarrollar el código, pero también encontré errores que tuve que revisar y corregir. Entendí que no es suficiente copiar un código, sino que debo comprobar que realmente cumpla las reglas solicitadas.

La próxima vez revisaría mejor los contratos antes de programar, comprobaría desde el principio la versión de Java y realizaría las pruebas a medida que desarrollo cada funcionalidad.

También verificaría las direcciones IP y los puertos antes de realizar una integración para evitar problemas de conexión.

Finalmente, comprendí la importancia de respetar los contratos y de utilizar pruebas que permitan detectar errores antes de entregar un proyecto.