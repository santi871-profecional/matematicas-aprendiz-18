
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

**Fecha:** 4 de diciembre de 2026.

### Reglas de negocio implementadas

- La ruta debe contener entre 2 y 30 puntos.
- Cada punto debe tener sus coordenadas X y Y.
- La distancia total corresponde a la suma de las distancias de los tramos consecutivos.
- En caso de empate entre dos tramos, se selecciona el primero.
- Si la solicitud es inválida, se devuelve un estado 400.
- Si el proveedor devuelve un error 400, el simulador responde con un estado 422.
- Si el proveedor no está disponible o supera el tiempo de espera configurado, se responde con un estado 503.

### Uso de inteligencia artificial

**Herramienta utilizada:** ChatGPT.

Se utilizó la inteligencia artificial como apoyo para desarrollar los DTO, el controlador, la lógica de negocio, el cliente REST, el manejo de excepciones y las pruebas automatizadas.

El código fue revisado y probado antes de subirlo al repositorio.

### Pruebas realizadas en Postman

| Prueba | Resultado esperado | Resultado obtenido |
|---|---|---|
| Ruta válida | 200 | 200 |
| Solicitud inválida | 400 | 400 |
| Datos rechazados por el proveedor | 422 | 422 |
| Proveedor no disponible | 503 | 503 |

Las cuatro pruebas fueron exitosas utilizando un proveedor simulado que se ejecutó de manera independiente en el puerto 8090.

### Error identificado en el código generado por IA

Durante la ejecución de las pruebas automatizadas se presentaron 20 errores de compilación debido a un conflicto entre las importaciones de MockRestRequestMatchers y MockMvcResultMatchers.

Ambas clases contenían el método jsonPath, lo cual generaba una ambigüedad.

**Solución aplicada:** reemplazar la importación general de MockRestRequestMatchers por las importaciones específicas requestTo y method.

Después de realizar la corrección, se ejecutaron nuevamente las pruebas y se obtuvo BUILD SUCCESS.

### Pruebas automatizadas

Se utilizaron JUnit 5, MockMvc y MockRestServiceServer para comprobar el funcionamiento del simulador sin depender del servicio real del compañero.

Resultados:

- Pruebas ejecutadas: 9.
- Pruebas exitosas: 9.
- Fallos: 0.
- Errores: 0.

### Error intencional

Se modificó temporalmente la condición compareTo de la clase RutaService, cambiando el operador mayor que (>) por mayor o igual que (>=).

Esta modificación provocó que, cuando dos tramos tenían la misma distancia, se seleccionara el último en lugar del primero.

**Prueba que detectó el error:** seleccionarPrimerTramoEnEmpate.

**Resultado esperado:** 1.

**Resultado obtenido:** 2.

Al ejecutar las pruebas se obtuvo BUILD FAILURE, con un fallo de nueve pruebas ejecutadas.

Posteriormente, se restauró la condición original y se ejecutó el comando mvnw.cmd clean test.

El resultado final fue BUILD SUCCESS, con nueve pruebas exitosas y cero errores.

### Registro de commits

- b6054c2: Implementación del simulador de rutas y consumo del servicio de geometría.
- 1e4c14e: Pruebas del simulador con JUnit y MockMvc.

Los cambios fueron publicados correctamente en GitHub.

### Reflexión

La inteligencia artificial facilitó el desarrollo del proyecto, pero fue necesario revisar el código y corregir los errores encontrados. Las pruebas permitieron verificar las reglas de negocio y comprobar que el sistema responde correctamente ante diferentes situaciones.

### Actividades pendientes

- Verificar la ejecución con Java 17.
- Realizar la integración con el servicio real del aprendiz 19.
- Registrar las evidencias de la integración real.
- Completar la documentación final de entrega.
