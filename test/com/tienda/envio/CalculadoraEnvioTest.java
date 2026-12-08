package com.tienda.envio;

import java.util.Locale;

/**
 * Pruebas unitarias para {@link CalculadoraEnvio}.
 */
public final class CalculadoraEnvioTest {

  private static final double TOLERANCIA = 0.001;

  private static int pruebasEjecutadas = 0;
  private static int pruebasFallidas = 0;

  private CalculadoraEnvioTest() {
    // Clase de pruebas; no debe instanciarse.
  }

  public static void main(String[] args) {
    probarCasosBase();
    probarCasosFrontera();
    probarValidacionImporte();
    probarClientesPremium();

    System.out.printf(Locale.US, "%nResumen: %d/%d pruebas exitosas.%n",
        pruebasEjecutadas - pruebasFallidas, pruebasEjecutadas);
    if (pruebasFallidas > 0) {
      System.exit(1);
    }
  }

  private static void probarCasosBase() {
    verificar("Pedido de $400.00 -> envío de $100.00",
        100.00, CalculadoraEnvio.calcularCostoEnvio(400.00));
    verificar("Pedido de $700.00 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(700.00));
    verificar("Pedido de $1200.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(1200.00));
  }

  private static void probarCasosFrontera() {
    verificar("Frontera $0.00 -> envío de $100.00",
        100.00, CalculadoraEnvio.calcularCostoEnvio(0.00));
    verificar("Frontera $499.99 -> envío de $100.00",
        100.00, CalculadoraEnvio.calcularCostoEnvio(499.99));
    verificar("Frontera $500.00 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(500.00));
    verificar("Frontera $999.99 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(999.99));
    verificar("Frontera $1000.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(1000.00));
  }

  private static void probarValidacionImporte() {
    verificarExcepcion("Importe negativo (-10.00) -> lanza IllegalArgumentException",
        () -> CalculadoraEnvio.calcularCostoEnvio(-10.00));
  }

  private static void probarClientesPremium() {
    verificar("Cliente Premium con pedido de $200.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(200.00, true));
    verificar("Cliente Premium con frontera $499.99 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(499.99, true));
    verificar("Cliente Premium con pedido de $700.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(700.00, true));
    verificar("Cliente Premium con pedido de $1200.00 -> envío gratis ($0.00)",
        0.00, CalculadoraEnvio.calcularCostoEnvio(1200.00, true));
    verificar("Cliente estándar (no Premium) con $400.00 -> envío de $100.00",
        100.00, CalculadoraEnvio.calcularCostoEnvio(400.00, false));
    verificar("Cliente estándar (no Premium) con $700.00 -> envío de $50.00",
        50.00, CalculadoraEnvio.calcularCostoEnvio(700.00, false));
    verificarExcepcion("Cliente Premium con importe negativo -> lanza IllegalArgumentException",
        () -> CalculadoraEnvio.calcularCostoEnvio(-5.00, true));
  }

  private static void verificar(String nombrePrueba, double esperado, double obtenido) {
    pruebasEjecutadas++;
    if (Math.abs(esperado - obtenido) < TOLERANCIA) {
      System.out.println("[PASS] " + nombrePrueba);
    } else {
      pruebasFallidas++;
      System.out.printf(Locale.US, "[FAIL] %s | esperado: %.2f, obtenido: %.2f%n",
          nombrePrueba, esperado, obtenido);
    }
  }

  private static void verificarExcepcion(String nombrePrueba, Runnable accion) {
    pruebasEjecutadas++;
    try {
      accion.run();
      pruebasFallidas++;
      System.out.println("[FAIL] " + nombrePrueba + " | no lanzó excepción");
    } catch (IllegalArgumentException e) {
      System.out.println("[PASS] " + nombrePrueba);
    }
  }
}
