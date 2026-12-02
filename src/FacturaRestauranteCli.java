case 3:
    System.out.print("Ingrese el valor del consumo: $");
    float subtotal = teclado.nextFloat(); 

    System.out.print("Ingrese el porcentaje de propina: ");
    float porcentaje = teclado.nextFloat();

    float propina = FacturaRestaurante.calcularPropina(subtotal, porcentaje);

    System.out.println("Valor de la propina: $" + propina);

    break;

case 4:  