import java.util.Scanner;

public class FacturaRestauranteCli {

    public static void iniciar() {
        Scanner teclado = new Scanner(System.in);

        // Logica para capturar datos de platos


        // Logica para capturar datos de bebidas
        

        // Logica para capturar dato de propina
        
        int opcion = 0;

        while (opcion > 5 || opcion < 1) {
            System.out.println("""

====== Menu de opciones ======
1. Calcular valor de platos
2. Calcular valor de bebidas
3. Calcular propina
4. Calcular total de la factura
5. Salir
""");
            System.out.print(">>>> Seleccione una opcion: ");
        
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    // Llamar funcion de platos
                    
                    break;

                case 2:
                    // Llamar funcion de bebidas
                    
                    break;

                case 3:
                    // Llamar funcion de propina
                        System.out.print("Ingrese el valor del consumo: $");
                        float subtotal = teclado.nextFloat();

                        System.out.print("Ingrese el porcentaje de propina: ");
                        float porcentaje = teclado.nextFloat();

                        float propina = FacturaRestaurante.calcularPropina(subtotal, porcentaje);

                        System.out.println("Valor de la propina: $" + propina);
                        
                    break;

                case 4:
                    // Llamar funcion de total
                    
                    break;

                case 5:
                    System.out.println("====== Programa finalizado ======");
                    break;
            
                default:
                    System.out.println("====== Opcion invalida, intente nuevamente ======");
                    break;
            }
        }
    }
}
