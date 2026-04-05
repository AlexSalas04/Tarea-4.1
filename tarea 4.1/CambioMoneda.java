import java.util.Scanner;

public class CambioMoneda {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);

        double pesos, resultado;
        String operacion;

        System.out.println("Ingresa la cantidad de pesos mexicanos que deseas convertir");
        pesos = teclado.nextDouble();
       
       System.out.println("Elige a que moneda deseas convertir (Dólar, Euro, Bath, Yen, Won, Dólar Australiano, Sol, Dólar Canadiense, Bolivar, Peso Argentino)"); 
        operacion = teclado.next();

        switch (operacion) {
            case "Dólar":
                resultado = (pesos * 0.058);
                System.out.println("El cambio de pesos a dólar es es:" + resultado);
            
                break;
            case "Euro":
                resultado = (pesos * 0.053);
                System.out.println("El cambio de pesos a euros es:" + resultado);

                break;
            case "Bath":
                resultado = (pesos * 2.10);
                System.out.println("El cambio de pesos a Bath es:" + resultado);

                break;

            case "Yen":
                resultado = (pesos * 8.70);
                System.out.println("El cambio de pesos a Yenes es:" + resultado);

            
                break;
            case "Won":
                resultado = (pesos * 77);
                System.out.println("El cambio de pesos a Wones es:" + resultado);

                break;
            case "Dólar Australiano":
                resultado = (pesos * 0.088);
                System.out.println("El cambio de pesos a Dólar Australino es:" + resultado);

                break;
            case "Pen":
                resultado = (pesos * 0.21);
                System.out.println("El cambio de pesos a Pen es:" + resultado);

                break;
            case "Dólar Canadiense":
                resultado = (pesos * 0.079);
                System.out.println("El cambio de pesos a Dólar canadiense es:" + resultado);

                break;
            case "Bolivar":
                resultado = (pesos * 2.10);
                System.out.println("El cambio de pesos a Bolivares es:" + resultado);

                break;

            case "Peso Argentino":
                resultado = (pesos * 50.0);
                System.out.println("El cambio de pesos a Peso Argentino es:" + resultado);

                break;
            default:
                System.out.println("Opción no valida");
                break;
        }
}
}


