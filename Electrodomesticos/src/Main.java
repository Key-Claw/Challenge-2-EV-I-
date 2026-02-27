public class Main {

    public static void main(String[] args) {

        // Creamos un array de 10 electrodomésticos
        Electrodomestico[] lista = new Electrodomestico[10];

        // Inicializamos el array con distintos objetos
        lista[0] = new Electrodomestico(200, "rojo", 'B', 20);
        lista[1] = new Lavadora(35, 300, "blanco", 'A', 40);
        lista[2] = new Television(50, true, 500, "negro", 'C', 30);
        lista[3] = new Lavadora();
        lista[4] = new Television();
        lista[5] = new Electrodomestico();
        lista[6] = new Lavadora(20, 250, "gris", 'D', 35);
        lista[7] = new Television(42, false, 400, "azul", 'B', 25);
        lista[8] = new Electrodomestico(150, 10);
        lista[9] = new Television(60, true, 600, "negro", 'A', 45);

        double sumaElectrodomesticos = 0;
        double sumaLavadoras = 0;
        double sumaTelevisiones = 0;

        // Recorremos el array y calculamos los precios finales
        for (Electrodomestico e : lista) {

            double precio = e.precioFinal();
            sumaElectrodomesticos += precio;

            if (e instanceof Lavadora) {
                sumaLavadoras += precio;
            }

            if (e instanceof Television) {
                sumaTelevisiones += precio;
            }
        }

        // Mostramos los resultados
        System.out.println("Total Electrodomésticos: " + sumaElectrodomesticos);
        System.out.println("Total Lavadoras: " + sumaLavadoras);
        System.out.println("Total Televisiones: " + sumaTelevisiones);
    }
}