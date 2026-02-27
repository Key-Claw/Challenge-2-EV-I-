public class Lavadora extends Electrodomestico {

    // Declaramos el atributo carga
    private double carga;

    // Declaramos constante por defecto
    private static final double CARGA_DEF = 5;

    // Constructor por defecto
    public Lavadora() {
        super();
        this.carga = CARGA_DEF;
    }

    // Constructor con precio y peso
    public Lavadora(double precioBase, double peso) {
        super(precioBase, peso);
        this.carga = CARGA_DEF;
    }

    // Constructor con todos los atributos
    public Lavadora(double carga, double precioBase,
                    String color, char consumoEnergetico, double peso) {
        super(precioBase, color, consumoEnergetico, peso);
        this.carga = carga;
    }

    public double getCarga() {
        return carga;
    }

    // Sobreescribimos precioFinal
    @Override
    public double precioFinal() {

        double precio = super.precioFinal();

        if (carga > 30) {
            precio += 50;
        }

        return precio;
    }
}