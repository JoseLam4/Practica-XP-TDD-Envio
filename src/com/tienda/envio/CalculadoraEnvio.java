package com.tienda.envio;

public class CalculadoraEnvio {

  public static double calcularCostoEnvio(double pedido) {
    if (pedido < 500) {
      return 100;
    } else if (pedido < 1000) {
      return 50;
    } else {
      return 0;
    }
  }
}
