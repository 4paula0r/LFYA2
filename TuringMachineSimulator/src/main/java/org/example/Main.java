package org.example;

/**
 * Simulador de Máquina de Turing
 * Punto de entrada de la aplicación.
 */
public class Main {
    public static void main(String[] args) {
        // Iniciar la interfaz gráfica en el hilo de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(() -> new TuringSimulator());
    }
}
