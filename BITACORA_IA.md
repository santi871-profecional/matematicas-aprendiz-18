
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
de respuesta.

## 5. Pruebas y errores introducidos a propósito

Pendiente.

## 6. Integración con el compañero

Pendiente.

## 7. Reflexión

Pendiente.
