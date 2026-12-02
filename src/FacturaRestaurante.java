import java.util.Scanner;

public class FacturaRestaurante {

    public static float calcularValorPlatos() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
=== Factura Restaurante ===
=PLATOS=
""");

        int cantidadPlatos;
        float valorPlato, totalPlatos;

        totalPlatos = 0;

        System.out.println("Ingrese la cantidad de platos");
        cantidadPlatos = scanner.nextInt();

        while (cantidadPlatos<1) {
            System.out.println("Ingrese una cantidad válida");
            cantidadPlatos = scanner.nextInt(); 
        }

        for (int i = 1; i<=cantidadPlatos; i++){
            System.out.println("Ingrese el valor del plato " + i + ": ");
            valorPlato = scanner.nextFloat();
            totalPlatos += valorPlato;
        }

        return totalPlatos;

    }

    public static void calcularValorBebidas() {
        

    }

    public static void calcularPropina() {

        
    }

    public static void calcularTotalFactura() {
        
        
    }
    
}
