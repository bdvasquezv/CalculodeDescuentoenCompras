
package com.mycompany.calculodedescuentoencompras;
public class CalculodeDescuentoenCompras
 {

    // Función para calcular descuento
    public static double calcular_descuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100); // Retorna solo el valor del descuento
    }

    // Sobrecarga con valor predeterminado (10%)
    public static double calcular_descuento(double montoTotal) {
        return calcular_descuento(montoTotal, 10); // Llama a la función con 10% por defecto
    }

    public static void main(String[] args) {
        // Primera llamada: solo monto total (se aplica 10% por defecto)
        double monto1 = 200.0;
        double descuento1 = calcular_descuento(monto1);
        double totalPagar1 = monto1 - descuento1;

        System.out.println("Compra 1:");
        System.out.println("Monto total: $" + monto1);
        System.out.println("Descuento aplicado (10%): $" + descuento1);
        System.out.println("Monto final a pagar: $" + totalPagar1);
        System.out.println();

        // Segunda llamada: monto total y porcentaje específico
        double monto2 = 500.0;
        double descuento2 = calcular_descuento(monto2, 15); // 15% de descuento
        double totalPagar2 = monto2 - descuento2;

        System.out.println("Compra 2:");
        System.out.println("Monto total: $" + monto2);
        System.out.println("Descuento aplicado (15%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + totalPagar2);
    }
}
