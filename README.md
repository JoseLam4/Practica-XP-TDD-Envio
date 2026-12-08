# Práctica: Ciclo Simplificado de XP y TDD — Costo de Envío

## Integrantes del equipo
- Tirado Lam José Carlos (Matrícula: 225213509)

## Objetivo
Experimentar un ciclo simplificado de **Extreme Programming (XP)** aplicando:
- User Story
- Pair Programming (con intercambio de roles *Driver* y *Navigator*)
- Test-Driven Development (TDD: *Red → Green → Refactor*)
- Simple Design
- Refactoring

## Historia de usuario
> Como cliente de una tienda en línea,  
> quiero conocer el costo de envío de mi pedido  
> para conocer el monto total antes de comprar.

### Reglas de negocio iniciales

| Importe del pedido | Costo de envío |
| --- | --- |
| Menos de $500 | $100 |
| $500 – $999.99 | $50 |
| $1,000 o más | Gratis ($0) |

## Paso 1: Casos de prueba y valores frontera

### Casos base
- `pedido = $400.00` → envío = `$100.00`
- `pedido = $700.00` → envío = `$50.00`
- `pedido = $1200.00` → envío = `$0.00`

### Análisis de casos frontera

| Valor frontera | Envío esperado | Justificación |
| --- | --- | --- |
| `$499.99` | `$100.00` | Es estrictamente menor a `$500.00`, por lo que corresponde la tarifa estándar. |
| `$500.00` | `$50.00` | Es el límite inferior inclusivo del rango `$500–$999.99`. |
| `$999.99` | `$50.00` | Es el límite superior inclusivo del rango `$500–$999.99`, todavía menor a `$1,000.00`. |
| `$1000.00` | `$0.00` | Es el límite inferior inclusivo de `$1,000 o más`, por lo que aplica envío gratis. |

Adicionalmente, durante la fase de refactorización se agregaron pruebas para `$0.00` (envío de `$100.00`) y para importes negativos (lanza `IllegalArgumentException`).

## Paso 5: Análisis del cambio del cliente
**Nuevo requerimiento:** *"Los clientes Premium siempre tienen envío gratuito."*

1. **¿Qué prueba nueva debemos escribir?**  
   Se agregaron pruebas para clientes Premium con importes en todos los rangos (`$200.00`, frontera `$499.99`, `$700.00` y `$1200.00`) verificando que el costo siempre sea `$0.00`; además de pruebas para clientes no Premium (`false`) confirmando que las tarifas regulares se mantienen y que un importe negativo sigue lanzando `IllegalArgumentException`.
2. **¿Qué código debemos modificar?**  
   En `CalculadoraEnvio` se añadió el método sobrecargado `calcularCostoEnvio(double importePedido, boolean esClientePremium)` incorporando la condición `if (esClientePremium || importePedido >= UMBRAL_ENVIO_GRATIS)` y haciendo que el método original `calcularCostoEnvio(double importePedido)` delegue a `calcularCostoEnvio(importePedido, false)`.
3. **¿Las pruebas anteriores continúan funcionando?**  
   Sí. Gracias a que se mantuvo la firma original mediante sobrecarga y se volvió a ejecutar toda la batería de pruebas, las 9 pruebas previas siguieron pasando junto con las 7 nuevas (16/16 exitosas).

## Paso 7: Preguntas de reflexión

### 1. ¿Qué ventaja tuvo escribir primero los casos de prueba?
Permitió clarificar desde el inicio las reglas de negocio y, sobre todo, el comportamiento exacto en los valores frontera (`$499.99`, `$500.00`, `$999.99` y `$1000.00`), evitando errores típicos de comparadores (`<` vs `<=`). Además, creó una red de seguridad automática que confirmó de inmediato cuándo la implementación era correcta y garantizó que no se rompiera nada al refactorizar ni al agregar nuevos requerimientos.

### 2. ¿Qué aportó trabajar en pareja?
La dinámica *Driver / Navigator* aportó revisión continua en tiempo real: mientras el *Driver* se enfocaba en escribir las pruebas y el código, el *Navigator* verificaba las reglas de negocio, los casos frontera y la legibilidad. Intercambiar roles antes del refactor permitió detectar oportunidades de mejora (como eliminar números mágicos con constantes y validar importes negativos) con una perspectiva fresca.

### 3. ¿Fue fácil incorporar el nuevo requerimiento?
Sí, fue muy sencillo y seguro. Como el código ya había sido refactorizado en una estructura limpia, pequeña y con constantes claras, el cambio requirió únicamente agregar una sobrecarga del método y una condición adicional, comprobando en segundos que tanto el nuevo comportamiento como el anterior funcionaban correctamente.

### 4. ¿Qué práctica de XP facilitó más el cambio?
La combinación de **TDD** con **Simple Design y Refactoring** fue clave: el diseño simple y refactorizado hizo que el cambio tocara muy pocas líneas de código sin acoplamiento innecesario, mientras que la suite de pruebas automatizadas de TDD dio confianza inmediata de que ninguna regla previa dejó de funcionar.

## Ejecución de las pruebas

```bash
javac -encoding UTF-8 -d out src/com/tienda/envio/CalculadoraEnvio.java test/com/tienda/envio/CalculadoraEnvioTest.java
java -cp out com.tienda.envio.CalculadoraEnvioTest
```
