public class Television extends Electrodomestico {

    private int resolucion;
    private boolean sintonizadorTDT;

    private static final int RESOLUCION_DEF = 20;
    private static final boolean TDT_DEF = false;

    // Constructor por defecto
    public Television() {
        super();
        this.resolucion = RESOLUCION_DEF;
        this.sintonizadorTDT = TDT_DEF;
    }

    // Constructor con precio y peso
    public Television(double precioBase, double peso) {
        super(precioBase, peso);
        this.resolucion = RESOLUCION_DEF;
        this.sintonizadorTDT = TDT_DEF;
    }

    // Constructor con todos los atributos
    public Television(int resolucion, boolean sintonizadorTDT,
                      double precioBase, String color,
                      char consumoEnergetico, double peso) {
        super(precioBase, color, consumoEnergetico, peso);
        this.resolucion = resolucion;
        this.sintonizadorTDT = sintonizadorTDT;
    }

    // Métodos get
    public int getResolucion() {
        return resolucion;
    }

    public boolean getSintonizadorTDT() {
        return sintonizadorTDT;
    }

    // Sobreescribimos precioFinal
    @Override
    public double precioFinal() {

        double precio = super.precioFinal();

        if (resolucion > 40) {
            precio += precio * 0.30;
        }

        if (sintonizadorTDT) {
            precio += 50;
        }

        return precio;
    }
}