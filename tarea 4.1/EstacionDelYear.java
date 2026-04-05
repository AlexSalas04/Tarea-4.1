import java.util.Scanner;

public class EstacionDelYear {
public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
int Mes;
System.out.println("Ingresa el número de mes:");
Mes = teclado.nextInt();
 
switch(Mes){
    case 1: 
        System.out.println("Es Invierno");
        break;
    case 2: 
        System.out.println("Es Invierno");
        break;
    case 3: 
        System.out.println("Es Invierno");
        break;
    case 4: 
        System.out.println("Es primavera");
        break;
    case 5: 
        System.out.println("Es Primavera");
        break;
    case 6: 
        System.out.println("Es Primavera");
        break;
    case 7: 
        System.out.println("Es Verano");
        break;
    case 8: 
        System.out.println("Es Verano");
        break;
    case 9: 
        System.out.println("Es Verano");
        break;
    case 10: 
        System.out.println("Es Otoño");
        break;
    case 11: 
        System.out.println("Es otoño");
        break;
    case 12: 
        System.out.println("Es Invierno");
        break;
default:
     System.out.println("El numero ingresado no es válido");
     break;

}



}    
}
