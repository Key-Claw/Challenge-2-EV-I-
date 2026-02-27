public class Electrodomestico {

    // Declaramos los atributos protegidos para que puedan heredarse
    protected double precioBase;
    protected String color;
    protected char consumoEnergetico;
    protected double peso;

    // Declaramos las constantes por defecto
    protected static final double PRECIO_BASE_DEF = 100;
    protected static final String COLOR_DEF = "blanco";
    protected static final char CONSUMO_DEF = 'F';
    protected static final double PESO_DEF = 5;

    // Declaramos los colores válidos
    protected static final String[] COLORES_VALIDOS = {
            "blanco", "negro", "rojo", "azul", "gris"
    };

    // Constructor por defecto
    public Electrodomestico() {
        this.precioBase = PRECIO_BASE_DEF;
        this.color = COLOR_DEF;
        this.consumoEnergetico = CONSUMO_DEF;
        this.peso = PESO_DEF;
    }

    // Constructor con precio y peso
    public Electrodomestico(double precioBase, double peso) {
        this.precioBase = precioBase;
        this.peso = peso;
        this.color = COLOR_DEF;
        this.consumoEnergetico = CONSUMO_DEF;
    }

    // Constructor con todos los atributos
    public Electrodomestico(double precioBase, String color,
                            char consumoEnergetico, double peso) {
        this.precioBase = precioBase;
        this.peso = peso;
        this.color = comprobarColor(color);
        this.consumoEnergetico = comprobarConsumoEnergetico(consumoEnergetico);
    }

    // Métodos get
    public double getPrecioBase() {
        return precioBase;
    }

    public String getColor() {
        return color;
    }

    public char getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public double getPeso() {
        return peso;
    }

    // Comprobamos que el consumo energético sea válido
    private char comprobarConsumoEnergetico(char letra) {
        if (letra >= 'A' && letra <= 'F') {
            return letra;
        }
        return CONSUMO_DEF;
    }

    // Comprobamos que el color sea válido
    private String comprobarColor(String color) {
        String colorLower = color.toLowerCase();
        for (String c : COLORES_VALIDOS) {
            if (c.equals(colorLower)) {
                return colorLower;
            }
        }
        return COLOR_DEF;
    }

    // Calculamos el precio final según consumo y peso
    public double precioFinal() {

        double incremento = 0;

        // Incremento según consumo energético
        switch (consumoEnergetico) {
            case 'A': incremento += 100; break;
            case 'B': incremento += 80; break;
            case 'C': incremento += 60; break;
            case 'D': incremento += 50; break;
            case 'E': incremento += 30; break;
            case 'F': incremento += 10; break;
        }

        // Incremento según peso
        if (peso >= 0 && peso <= 19) {
            incremento += 30;
        } else if (peso <= 49) {
            incremento += 50;
        } else if (peso <= 79) {
            incremento += 80;
        } else {
            incremento += 100;
        }

        return precioBase + incremento;
    }
}