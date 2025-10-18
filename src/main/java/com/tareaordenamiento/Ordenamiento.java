package com.tareaordenamiento;

import org.jfree.chart.ChartPanel;
import org.jfree.chart.ChartUtils;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Programa para comparar el tiempo de ejecucion de 3 metodos de sumatorio de N nuemros.
 */
public class Ordenamiento {

    public static void main(String[] args) {
        List<ResultadoPrueba> resultados = ejecutarPruebas();

        // Se mostrara la grafica en un frame 
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Rendimiento de Algoritmos de Sumatoria");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ChartPanel panel = Grafica.crearPanelGrafica(resultados);
            ventana.setContentPane(panel);
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }

    //Se ejecutan las pruebas con numeros del 100 - 10000000
    public static List<ResultadoPrueba> ejecutarPruebas() {
        int[] valoresN = {100, 1_000, 10_000, 100_000, 1_000_000, 10_000_000, 100_000_000};
        List<ResultadoPrueba> resultados = new ArrayList<>();

        for (int n : valoresN) {
            System.out.println("Probando con N = " + NumberFormat.getInstance().format(n));

            long inicio = System.nanoTime();
            sumaIterativa(n);
            long tiempoIterativo = System.nanoTime() - inicio;

            inicio = System.nanoTime();
            sumaGauss(n);
            long tiempoGauss = System.nanoTime() - inicio;

            long tiempoRecursivo = -1; //-1 no ejecutado
            if (n <= 10000) { // Para evitar que se desborde la pilas
                try {
                    inicio = System.nanoTime();
                    sumaRecursiva(n);
                    tiempoRecursivo = System.nanoTime() - inicio;
                } catch (StackOverflowError e) {
                    tiempoRecursivo = -2; // error de pila
                }
            }

            ResultadoPrueba resultado = new ResultadoPrueba(n, tiempoIterativo, tiempoGauss, tiempoRecursivo);
            resultados.add(resultado);

            //Resultados en consla de cada uno de los metodos en tiempo de ns
            System.out.println("Iterativo: " + tiempoIterativo + " ns");
            System.out.println("Gauss: " + tiempoGauss + " ns");
            if (tiempoRecursivo == -1) {
                System.out.println("Recursivo: No ejecutado");
            } else if (tiempoRecursivo == -2) {
                System.out.println("Recursivo: StackOverflow");
            } else {
                System.out.println("Recursivo: " + tiempoRecursivo + " ns");
            }
            System.out.println("-----------------------------");
        }
        return resultados;
    }


    //Metodos

    // Forma iterativa
    public static long sumaIterativa(int n) {
        long total = 0;
        for (int i = 1; i <= n; i++) total += i;
        return total;
    }

    //  Gauss
    public static long sumaGauss(int n) {
        return (long) n * (n + 1) / 2;
    }

    // Forma recursiva
    public static long sumaRecursiva(int n) {
        if (n <= 1) return n;
        return n + sumaRecursiva(n - 1);
    }

    // Clase para guardar los resultados de cada prueba
    public static class ResultadoPrueba {
        private final String n;
        private final String tiempoIterativo;
        private final String tiempoGauss;
        private final String tiempoRecursivo;
        private final long tiempoRecursivoRaw;

        public ResultadoPrueba(int n, long tiempoIterativo, long tiempoGauss, long tiempoRecursivo) {
            NumberFormat formato = NumberFormat.getNumberInstance(Locale.US);
            this.n = formato.format(n);
            this.tiempoIterativo = formato.format(tiempoIterativo);
            this.tiempoGauss = formato.format(tiempoGauss);
            this.tiempoRecursivoRaw = tiempoRecursivo;

            if (tiempoRecursivo == -1) this.tiempoRecursivo = "No ejecutado";
            else if (tiempoRecursivo == -2) this.tiempoRecursivo = "StackOverflow";
            else this.tiempoRecursivo = formato.format(tiempoRecursivo);
        }

        public String getN() 
        { 
            return n; 
        }
        public String getTiempoIterativo() 
        { 
            return tiempoIterativo; 
        }
        public String getTiempoGauss() 
        { 
            return tiempoGauss; 
        }
        public long getTiempoRecursivoRaw() 
        { 
            return tiempoRecursivoRaw; 
        }
        public String getTiempoRecursivo() 
        { 
            return tiempoRecursivo; 
        }
    }
}