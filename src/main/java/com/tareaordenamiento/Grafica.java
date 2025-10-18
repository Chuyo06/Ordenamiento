package com.tareaordenamiento;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.LogarithmicAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.awt.Color;
import java.util.List;

/**
 * Clase para crear las linea de la grafica con JFreeChart
 */
public class Grafica {

    /**
     * Crea un panel con la grafica de los datos recibidps
     * @param resultados Lista de resultados de las pruebas.
     * @return Un ChartPanel 
     */
    public static ChartPanel crearPanelGrafica(List<Ordenamiento.ResultadoPrueba> resultados) {
        XYSeriesCollection datos = crearDatos(resultados);

        JFreeChart grafica = ChartFactory.createXYLineChart(
                "Algoritmos de Sumatoria",
                "Valor de N",
                "Tiempo de ejecucion (ns)",
                datos
        );

        XYPlot plot = grafica.getXYPlot();

        // ejes logaritmicos oara vizualizar los valores
        LogarithmicAxis ejeX = new LogarithmicAxis("Valor de N (log)");
        LogarithmicAxis ejeY = new LogarithmicAxis("Tiempo (ns) (log)");
        plot.setDomainAxis(ejeX);
        plot.setRangeAxis(ejeY);

        // colores para la slineas
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesPaint(0, new Color(91, 39, 245)); 
        renderer.setSeriesPaint(1, new Color(242, 135, 12));  
        renderer.setSeriesPaint(2, new Color(242, 12, 219));  

        plot.setRenderer(renderer);
        plot.setBackgroundPaint(Color.white);
        plot.setRangeGridlinesVisible(true);
        plot.setRangeGridlinePaint(Color.GRAY);
        plot.setDomainGridlinesVisible(true);
        plot.setDomainGridlinePaint(Color.GRAY);

        grafica.getLegend().setBackgroundPaint(Color.white);
        grafica.setBackgroundPaint(new Color(240, 240, 240));

        return new ChartPanel(grafica);
    }

    /**
     * Convierte la lista de resultados en datos para la grafica
     * @param resultados 
     * @return datos para graficar
     */
    private static XYSeriesCollection crearDatos(List<Ordenamiento.ResultadoPrueba> resultados) {
        XYSeries serieIterativa = new XYSeries("Iterativo");
        XYSeries serieGauss = new XYSeries("Gauss");
        XYSeries serieRecursiva = new XYSeries("Recursivo");

        for (Ordenamiento.ResultadoPrueba resultado : resultados) {
            double n = Double.parseDouble(resultado.getN().replace(",", ""));
            double tiempoIterativo = Double.parseDouble(resultado.getTiempoIterativo().replace(",", ""));
            double tiempoGauss = Math.max(1.0, Double.parseDouble(resultado.getTiempoGauss().replace(",", "")));
            long tiempoRecursivoRaw = resultado.getTiempoRecursivoRaw();

            serieIterativa.add(n, tiempoIterativo);
            serieGauss.add(n, tiempoGauss);

            if (tiempoRecursivoRaw > 0) {
                serieRecursiva.add(n, (double) tiempoRecursivoRaw);
            }
        }

        XYSeriesCollection datos = new XYSeriesCollection();
        datos.addSeries(serieIterativa);
        datos.addSeries(serieGauss);
        datos.addSeries(serieRecursiva);

        return datos;
    }
}