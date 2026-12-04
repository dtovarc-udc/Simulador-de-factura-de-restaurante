import java.util.Scanner;

public class FacturaRestaurante {

    public static void calcularValorPlatos() {
        Scanner scanner = new Scanner(System.in);

        float totalPlatos = FacturaRestauranteCli.totalPlatos;
        System.out.println("El costo de todos los platos es de: " + totalPlatos);
        
    }

    public static void calcularValorBebidas(float[] precios) {
        float total_bebidas = 0;
        
        for(float precio : precios){
            total_bebidas += precio;
        }

        System.out.println("Las bebidas suman en total: $" + total_bebidas);

    }

    public static void calcularPropina() {

        
    }

    public static float calcularTotalFactura(float totalPlatos, float totalBebidas, float propina) {
    float total = totalPlatos + totalBebidas + propina;

    System.out.println("Platos:   $" + totalPlatos);
    System.out.println("Bebidas:  $" + totalBebidas);
    System.out.println("Propina:  $" + propina);
    System.out.println("TOTAL A PAGAR: $" + total);

    return total;
}
    
}
