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

    public static float calcularPropina(float subtotal, float porcentaje) {

        float valorPropina = 0;

        valorPropina = subtotal * porcentaje / 100;

        return valorPropina;
    }

    public static void calcularTotalFactura() {

    }


    }

