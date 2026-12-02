# Sistema de Análisis de Eficiencia Energética de Electrodomésticos

## Descripción

Este proyecto consiste en un sistema desarrollado en Java que permite analizar el consumo eléctrico y los costos operativos de diferentes electrodomésticos.

Mediante programación orientada a objetos, se implementa una clase principal `Electrodomestico` y dos clases derivadas: `Lavarropa` y `Heladera`. Cada tipo de electrodoméstico calcula sus costos teniendo en cuenta sus características particulares y su categoría de eficiencia energética.

El programa genera un resumen individual de cada producto y compara sus costos operativos anuales para identificar cuál resulta más económico de mantener.

## Funcionamiento del programa

El sistema realiza las siguientes operaciones:

1. Crea un catálogo con cuatro electrodomésticos de diferentes marcas y características.
2. Calcula el consumo eléctrico anual estimado en kWh.
3. Aplica un factor de consumo según la categoría energética (A, B, C, D o E).
4. Calcula el gasto eléctrico anual utilizando una tarifa de $120 por kWh.
5. Incorpora las tasas anuales correspondientes a cada categoría energética.
6. Calcula el costo operativo anual y el costo total de propiedad durante cinco años.
7. Muestra las características particulares de lavarropas y heladeras.
8. Calcula el costo operativo anual del conjunto.
9. Identifica el electrodoméstico con el menor costo operativo anual.

## Clases principales

### 1. Electrodomestico.java

Es la clase base del sistema. Contiene los atributos comunes a todos los electrodomésticos:

- `marca`: fabricante del producto.
- `modelo`: modelo del electrodoméstico.
- `precioBase`: precio de compra.
- `coeficienteConsumo`: consumo nominal anual en kWh.
- `categoriaEnergetica`: clasificación energética.

Sus principales métodos son:

- `calcularConsumoAnualKwh()`: calcula el consumo anual según la categoría energética.
- `estimarGastoElectricoAnual()`: estima el gasto de electricidad.
- `calcularCostoOperativoAnual()`: suma el gasto eléctrico y la tasa correspondiente.
- `calcularCostoTotalPropiedad()`: calcula el precio de compra más los costos operativos durante una cantidad determinada de años.
- `mostrarResumen()`: presenta la información económica y energética del producto.

### 2. Lavarropa.java

Hereda de `Electrodomestico` y agrega características específicas:

- `capacidadKg`: capacidad del tambor.
- `programasLavado`: cantidad de programas disponibles.

Sobrescribe los métodos de consumo y costo operativo para considerar:

- El aumento del consumo eléctrico según la capacidad del tambor.
- Un costo adicional anual de agua y jabón de $1.800 por cada kilogramo de capacidad.

### 3. Heladera.java

Hereda de `Electrodomestico` y agrega:

- `capacidadFreezerLitros`: capacidad del freezer.
- `noFrost`: indica si cuenta con tecnología No Frost.

Sobrescribe el cálculo del consumo eléctrico para incorporar:

- Un aumento del 0,1 % por cada litro de capacidad del freezer.
- Un aumento adicional del 10 % cuando dispone de tecnología No Frost.

### 4. Main.java

Contiene el método principal y ejecuta la simulación.

Crea un catálogo de cuatro productos:

- Electrodoméstico genérico.
- Lavarropa Drean Next 8.14.
- Heladera Whirlpool WRM45.
- Heladera Gafa HGF 358.

Recorre el catálogo utilizando un arreglo de tipo `Electrodomestico`, muestra los resúmenes y compara los costos operativos anuales.

## Resultados esperados

El programa obtiene los siguientes valores:

| Electrodoméstico | Consumo anual | Costo operativo anual |
|---|---:|---:|
| Genérica Estándar | 400,00 kWh | $49.500,00 |
| Drean Next 8.14 | 240,00 kWh | $459.300,00 |
| Whirlpool WRM45 | 428,40 kWh | $55.808,00 |
| Gafa HGF 358 | 529,00 kWh | $69.380,00 |

**Resumen general:**

- Costo operativo anual del conjunto: **$633.988,00**.
- Electrodoméstico con menor costo operativo anual: **Genérica Estándar**.
- Costo operativo anual más bajo: **$49.500,00**.

## Conceptos de programación aplicados

- **Herencia:** `Lavarropa` y `Heladera` heredan de `Electrodomestico`.
- **Encapsulamiento:** utilización de atributos privados y métodos de acceso.
- **Polimorfismo:** arreglo de tipo `Electrodomestico` que contiene objetos de distintas clases.
- **Sobrescritura de métodos:** implementación personalizada de `calcularConsumoAnualKwh()`, `calcularCostoOperativoAnual()` y `mostrarResumen()`.
- **Abstracción:** reutilización de características y comportamientos comunes en la clase principal.
- **Arreglos de objetos:** almacenamiento y recorrido de diferentes electrodomésticos.
- **Estructuras de control:** utilización de ciclos y condicionales para comparar costos.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Programación orientada a objetos.

## Ejecución del proyecto

<img width="415" height="810" alt="image" src="https://github.com/user-attachments/assets/2db1e005-6597-4e61-b9a2-099795149b2b" />
<img width="498" height="147" alt="image" src="https://github.com/user-attachments/assets/c140c2ab-76dc-4cd7-a31b-77b662d09e5c" />

## Estructura del proyecto

```text
SistemaEficienciaEnergetica/
├── src/
│   ├── Electrodomestico.java
│   ├── Lavarropa.java
│   ├── Heladera.java
│   └── Main.java
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos fundamentales de programación orientada a objetos mediante un sistema de análisis de electrodomésticos, utilizando herencia, encapsulamiento, polimorfismo y sobrescritura de métodos para calcular y comparar el consumo energético y los costos de mantenimiento.

## Autor

Proyecto académico desarrollado como práctica de programación en Java.
