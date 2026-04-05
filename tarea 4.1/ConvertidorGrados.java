import java.util.Scanner;

public class ConvertidorGrados {


    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);

        double grados, resultado;
        String operacion;

       System.out.println("Ingresa la temperatura en grados celcius");
        grados = teclado.nextDouble();
       
       System.out.println("Elige a que tipo de grados deseas convertir (Farenheit, Kelvin)"); 
        operacion = teclado.next();

        switch (operacion) {
            case "Farenheit":
                resultado = (grados * 9/5) + 32;
                System.out.println("La temperatura en grados Farenheit es:" + resultado);
            
                break;
            case "Kelvin":
                resultado = (grados + 273.15);
                System.out.println("La temperatura en grados Kelvin es:" + resultado);

                break;

            default:
                System.out.println("Opción no valida");
                break;
        }


    }
}

