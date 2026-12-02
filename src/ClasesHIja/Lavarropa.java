package ClasesHIja;

import ClasePadre.Electrodomestico;

public class Lavarropa extends Electrodomestico {
    private static final double CAPACIDAD_REFERENCIA_KG = 7.0;
    private static final double COSTO_AGUA_Y_JABON_POR_KG = 1800; // anual, por kg de capacidad

    private int capacidadKg;
    private int programasLavado;

    public Lavarropa(String marca, String modelo, double precioBase,
                     double coeficienteConsumo, char categoriaEnergetica,
                     int capacidadKg, int programasLavado) {
        super(marca, modelo, precioBase, coeficienteConsumo, categoriaEnergetica);
        this.capacidadKg = capacidadKg;
        this.programasLavado = programasLavado;
    }

    public int getCapacidadKg() { return capacidadKg; }
    public int getProgramasLavado() { return programasLavado; }

    @Override
    public String getTipo() { return "LAVARROPA"; }

    // Un tambor más grande consume más que el equipo de referencia
    @Override
    public double calcularConsumoAnualKwh() {
        return super.calcularConsumoAnualKwh() * (capacidadKg / CAPACIDAD_REFERENCIA_KG);
    }

    // Además de la electricidad, suma agua y detergente
    @Override
    public double calcularCostoOperativoAnual() {
        return super.calcularCostoOperativoAnual() + capacidadKg * COSTO_AGUA_Y_JABON_POR_KG;
    }

    @Override
    public void mostrarResumen() {
        super.mostrarResumen();
        System.out.println("Capacidad: " + capacidadKg + " kg | Programas de lavado: " + programasLavado);
    }
}