
import java.util.Scanner;
public class PrecioConDescuento {


public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
double Precio;

double operacion;
System.out.println("Ingresa el precio del producto:");
Precio = teclado.nextDouble();


if (Precio <= 100) {
    System.out.println("El producto no tiene descuento:");

}else if (Precio > 100 && Precio <= 200) {
    operacion = Precio * 0.90;
    System.out.println("El precio final es:" + operacion);

}else if (Precio > 200 && Precio <= 500) {
    operacion = Precio * 0.80;
    System.out.println("El precio final es:" + operacion);

}else if (Precio > 500) {
    operacion = Precio * 0.75;
    System.out.println("El precio final es:" + operacion);
}
}
}