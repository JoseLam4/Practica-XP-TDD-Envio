package com.tienda.envio;

public class CalculadoraEnvioTest {

  private static int pruebasEjecutadas = 0;
  private static int pruebasFallidas = 0;

  public static void main(String[] args) {
    // Casos base definidos en el Paso 1
    verificar("Pedido de $400.00 -> envío de $100.00",
        100.00, CalculadoraEnvio.calcularCostoEnvio(400.00));
    verificar("Pedido de $700.00 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(700.00));
    verificar("Pedido de $1200.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(1200.00));

    // Casos frontera
    verificar("Frontera $499.99 -> envío de $100.00",
        100.00, CalculadoraEnvio.calcularCostoEnvio(499.99));
    verificar("Frontera $500.00 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(500.00));
    verificar("Frontera $999.99 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(999.99));
    verificar("Frontera $1000.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(1000.00));

    System.out.printf("%nResumen: %d/%d pruebas exitosas.%n",
        pruebasEjecutadas - pruebasFallidas, pruebasEjecutadas);
    if (pruebasFallidas > 0) {
      System.exit(1);
    }
  }

  private static void verificar(String nombrePrueba, double esperado, double obtenido) {
    pruebasEjecutadas++;
    if (Math.abs(esperado - obtenido) < 0.001) {
      System.out.println("[PASS] " + nombrePrueba);
    } else {
      pruebasFallidas++;
      System.out.printf("[FAIL] %s | esperado: %.2f, obtenido: %.2f%n",
          nombrePrueba, esperado, obtenido);
    }
  }
}
