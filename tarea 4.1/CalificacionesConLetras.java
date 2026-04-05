
import java.util.Scanner;

public class CalificacionesConLetras {

    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

        int Calificacion;
        System.out.println("Ingresa la calificación");
        Calificacion = teclado.nextInt();
        if (Calificacion >= 90 && Calificacion <= 100) {
            System.out.println("A");
        }else if (Calificacion >= 80 && Calificacion <= 89) {
            System.out.println("B");
        }else if (Calificacion >= 70 && Calificacion <= 79) {
            System.out.println("C");  
        }else if (Calificacion >= 60 && Calificacion <= 69) {
            System.out.println("D");      
        }else{
            System.out.println("F");      
        }{
            
        }    
        }
    }


