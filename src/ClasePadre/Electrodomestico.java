package ClasePadre;

public class Electrodomestico {
    private static final double TARIFA_KWH = 120; // costo de cada kWh

    protected String marca;
    protected String modelo;
    protected double precioBase;
    protected double coeficienteConsumo;  // consumo nominal base, en kWh por año
    protected char categoriaEnergetica;   // 'A' (más eficiente) a 'E'

    public Electrodomestico(String marca, String modelo, double precioBase,
                            double coeficienteConsumo, char categoriaEnergetica) {
        this.marca = marca;
        this.modelo = modelo;
        this.precioBase = precioBase;
        this.coeficienteConsumo = coeficienteConsumo;
        this.categoriaEnergetica = Character.toUpperCase(categoriaEnergetica);
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPrecioBase() { return precioBase; }
    public char getCategoriaEnergetica() { return categoriaEnergetica; }

    public String getTipo() { return "ELECTRODOMÉSTICO"; }

    // Cuanto mejor la categoría, menos consume respecto del valor nominal
    protected double getFactorCategoria() {
        switch (categoriaEnergetica) {
            case 'A': return 0.70;
            case 'B': return 0.85;
            case 'C': return 1.00;
            case 'D': return 1.15;
            default:  return 1.30;
        }
    }

    // Tasa anual que se suma según la categoría (mayor consumo, mayor tasa)
    protected double getTasaCategoria() {
        switch (categoriaEnergetica) {
            case 'A': return 0;
            case 'B': return 500;
            case 'C': return 1500;
            case 'D': return 3000;
            default:  return 5000;
        }
    }

    public double calcularConsumoAnualKwh() {
        return coeficienteConsumo * getFactorCategoria();
    }

    public double estimarGastoElectricoAnual() {
        return calcularConsumoAnualKwh() * TARIFA_KWH;
    }

    // Costo operativo = gasto eléctrico + tasa de la categoría
    public double calcularCostoOperativoAnual() {
        return estimarGastoElectricoAnual() + getTasaCategoria();
    }

    // Precio de compra más lo que cuesta mantenerlo funcionando
    public double calcularCostoTotalPropiedad(int anios) {
        return precioBase + calcularCostoOperativoAnual() * anios;
    }

    public void mostrarResumen() {
        System.out.println("--- [" + getTipo() + "] " + marca + " " + modelo + " ---");
        System.out.println("Precio de lista: $" + String.format("%.2f", precioBase));
        System.out.println("Categoría energética: " + categoriaEnergetica);
        System.out.println("Consumo anual estimado: " + String.format("%.2f", calcularConsumoAnualKwh()) + " kWh");
        System.out.println("Gasto eléctrico anual: $" + String.format("%.2f", estimarGastoElectricoAnual()));
        System.out.println("Costo operativo anual: $" + String.format("%.2f", calcularCostoOperativoAnual()));
        System.out.println("Costo total a 5 años: $" + String.format("%.2f", calcularCostoTotalPropiedad(5)));
    }
}