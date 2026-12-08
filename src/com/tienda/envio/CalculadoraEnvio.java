package com.tienda.envio;

/**
 * Calcula el costo de envío de pedidos en una tienda en línea según las reglas de negocio vigentes.
 */
public final class CalculadoraEnvio {

  public static final double UMBRAL_ENVIO_REDUCIDO = 500.00;
  public static final double UMBRAL_ENVIO_GRATIS = 1000.00;

  public static final double COSTO_ENVIO_ESTANDAR = 100.00;
  public static final double COSTO_ENVIO_REDUCIDO = 50.00;
  public static final double COSTO_ENVIO_GRATIS = 0.00;

  private CalculadoraEnvio() {
    // Clase de utilidad; no debe instanciarse.
  }

  /**
   * Calcula el costo de envío para un pedido estándar según su importe.
   *
   * @param importePedido monto total del pedido (debe ser mayor o igual a cero)
   * @return costo de envío correspondiente
   * @throws IllegalArgumentException si {@code importePedido} es negativo o no es un número finito
   */
  public static double calcularCostoEnvio(double importePedido) {
    validarImporte(importePedido);

    if (importePedido >= UMBRAL_ENVIO_GRATIS) {
      return COSTO_ENVIO_GRATIS;
    }
    if (importePedido >= UMBRAL_ENVIO_REDUCIDO) {
      return COSTO_ENVIO_REDUCIDO;
    }
    return COSTO_ENVIO_ESTANDAR;
  }

  /**
   * Calcula el costo de envío considerando si el cliente es Premium.
   *
   * @param importePedido monto total del pedido (debe ser mayor o igual a cero)
   * @param esClientePremium {@code true} si el cliente cuenta con membresía Premium
   * @return costo de envío correspondiente
   * @throws IllegalArgumentException si {@code importePedido} es negativo o no es un número finito
   */
  public static double calcularCostoEnvio(double importePedido, boolean esClientePremium) {
    // Pendiente de implementar la regla de clientes Premium (fase Red).
    return calcularCostoEnvio(importePedido);
  }

  private static void validarImporte(double importePedido) {
    if (!Double.isFinite(importePedido) || importePedido < 0) {
      throw new IllegalArgumentException(
          "El importe del pedido debe ser un valor numérico mayor o igual a cero.");
    }
  }
}
