import java.util.Scanner;

public class FacturaRestaurante {

    public static void calcularValorPlatos() {
        Scanner scanner = new Scanner(System.in);

        float totalPlatos = FacturaRestauranteCli.totalPlatos;
        System.out.println("El costo de todos los platos es de: " + totalPlatos);
        
    }

    public static float calcularValorBebidas(float[] precios) {
        float total_bebidas = 0;
        
        for(float precio : precios){
            total_bebidas += precio;
        }

        System.out.println("Las bebidas suman en total: $" + total_bebidas);
        return total_bebidas;
    }

    public static void calcularPropina() {

        
    }

    public static void calcularTotalFactura() {
        
        
    }
    
}
