package ClasesHIja;

import ClasePadre.Electrodomestico;

public class Heladera extends Electrodomestico {
    private static final double AUMENTO_NO_FROST = 0.10;      // resistencias y ventiladores
    private static final double AUMENTO_POR_LITRO_FREEZER = 0.001; // 0,1% por litro

    private int capacidadFreezerLitros;
    private boolean noFrost;

    public Heladera(String marca, String modelo, double precioBase,
                    double coeficienteConsumo, char categoriaEnergetica,
                    int capacidadFreezerLitros, boolean noFrost) {
        super(marca, modelo, precioBase, coeficienteConsumo, categoriaEnergetica);
        this.capacidadFreezerLitros = capacidadFreezerLitros;
        this.noFrost = noFrost;
    }

    public int getCapacidadFreezerLitros() { return capacidadFreezerLitros; }
    public boolean tieneNoFrost() { return noFrost; }

    @Override
    public String getTipo() { return "HELADERA"; }

    // Más freezer y tecnología No Frost aumentan el consumo
    @Override
    public double calcularConsumoAnualKwh() {
        double aumento = capacidadFreezerLitros * AUMENTO_POR_LITRO_FREEZER
                + (noFrost ? AUMENTO_NO_FROST : 0);
        return super.calcularConsumoAnualKwh() * (1 + aumento);
    }

    @Override
    public void mostrarResumen() {
        super.mostrarResumen();
        System.out.println("Freezer: " + capacidadFreezerLitros + " L | No Frost: " + (noFrost ? "Sí" : "No"));
    }
}