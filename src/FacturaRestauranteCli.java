import java.util.Scanner;

public class FacturaRestauranteCli {

    public static int cantidadPlatos;
    public static float valorPlato, totalPlatos;

    public static void iniciar() {
        Scanner teclado = new Scanner(System.in);

        // Logica para capturar datos de platos

        System.out.println("Ingrese la cantidad de platos");
        cantidadPlatos = teclado.nextInt();

        while (cantidadPlatos<1) {
            System.out.println("Ingrese una cantidad válida");
            cantidadPlatos = teclado.nextInt(); 
        }

        for (int i = 1; i<=cantidadPlatos; i++){
            System.out.println("Ingrese el valor del plato " + i + ": ");
            valorPlato = teclado.nextFloat();
            totalPlatos += valorPlato;
        }

        // Logica para capturar datos de bebidas
        System.out.print(">>>> Cuantas bebidas desea ingresar?: ");
        int nBebidas = teclado.nextInt();

        while (nBebidas<1) {
            System.out.println("\n==== Cantidad inválida, intente de nuevo ====");
            System.out.print(">>>> Cuantas bebidas desea ingresar?: ");
            nBebidas = teclado.nextInt(); 
        }
        
        float[] precios_bebidas = new float[nBebidas];
        for(int i = 0; i < nBebidas; i++){
            System.out.print(">> Precio de la bebida #"+ (i+1) +": $");
            precios_bebidas[i] = teclado.nextFloat();
        }
        

        // Logica para capturar dato de propina
        
        int opcion = 0;

        while (opcion > 5 || opcion < 1) {
            System.out.println("""
\n====== Menu de opciones ======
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
                    FacturaRestaurante.calcularValorPlatos();
                    
                    break;

                case 2:
                    // Llamar funcion de bebidas
                    System.out.println("====== Calculando el valor de las bebidas ======");
                    FacturaRestaurante.calcularValorBebidas(precios_bebidas);
                    break;

                case 3:
                    // Llamar funcion de propina
                    
                    break;

                case 4: {
    float totalBebidas = 0;
    for (float p : precios_bebidas) {
        totalBebidas += p;
    }
    float subtotal = FacturaRestauranteCli.totalPlatos + totalBebidas;
    float propina = subtotal * 0.10f;
    FacturaRestaurante.calcularTotalFactura(FacturaRestauranteCli.totalPlatos, totalBebidas, propina);
    break;
}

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
