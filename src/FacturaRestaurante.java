public class FacturaRestaurante {

    public static void calcularValorPlatos() {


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

    public static void calcularTotalFactura() {
        
        
    }
    
}
