import java.util.Scanner;
public class CalificacionesFinales {


public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
double Calificación_parcial, Calificación_proyecto, Calificación_Examen;

double operacion;
System.out.println("Ingresa la calificación parcial (de 0 a 100):");
Calificación_parcial = teclado.nextDouble();
System.out.println("Ingresa la calificación de proyecto (de 0 a 100):");
Calificación_proyecto = teclado.nextDouble();
System.out.println("Ingresa la calificación del examen final (de 0 a 100):");
Calificación_Examen = teclado.nextDouble();

if (Calificación_parcial >= 0 && Calificación_parcial <= 100 && Calificación_proyecto >= 0 && Calificación_proyecto <= 100 && Calificación_Examen >= 0 && Calificación_Examen <= 100) {
    

operacion = (Calificación_parcial * 0.40) + (Calificación_proyecto * 0.30) + (Calificación_Examen * 0.30);

System.out.println("El promedio final es:"+ operacion);

}  else{ 
    System.out.println("No entra en el rango de calificaciónes");
}  
}
}