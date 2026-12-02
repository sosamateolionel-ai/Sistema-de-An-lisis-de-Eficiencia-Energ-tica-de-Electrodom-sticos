import ClasePadre.Electrodomestico;
import ClasesHIja.Heladera;
import ClasesHIja.Lavarropa;

void main() {

    Electrodomestico[] catalogo = {
            new Electrodomestico("Genérica", "Estándar", 100000, 400, 'C'),
            new Lavarropa("Drean", "Next 8.14", 650000, 300, 'A', 8, 12),
            new Heladera("Whirlpool", "WRM45", 900000, 450, 'B', 80, true),
            new Heladera("Gafa", "HGF 358", 500000, 400, 'D', 60, false)
    };

    System.out.println("=== RESUMEN DE EFICIENCIA ENERGÉTICA ===\n");
    double totalOperativo = 0;
    Electrodomestico masEconomico = catalogo[0];
    for (Electrodomestico e : catalogo) {
        e.mostrarResumen();
        System.out.println();
        totalOperativo += e.calcularCostoOperativoAnual();
        if (e.calcularCostoOperativoAnual() < masEconomico.calcularCostoOperativoAnual()) {
            masEconomico = e;
        }
    }

    System.out.println("------------------------------------");
    System.out.printf("Costo operativo anual del conjunto: $%.2f%n", totalOperativo);
    System.out.printf("Menor costo operativo anual: %s %s ($%.2f)%n",
            masEconomico.getMarca(), masEconomico.getModelo(),
            masEconomico.calcularCostoOperativoAnual());

}
