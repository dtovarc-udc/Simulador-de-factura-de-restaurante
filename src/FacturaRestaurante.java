public static void calcularPropina(float subtotal, float porcentaje) {
    float total_propina = 0; 

    total_propina = subtotal * porcentaje / 100;

    System.out.println("La propina es de: $" + total_propina);
}
