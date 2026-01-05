import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Mi primer programa en Java");

        Scanner teclado = new Scanner(System.in);

        //Pedir datos del alumno//
        System.out.println("Ingrese el nombre del alumno");
        String nombre = teclado.nextLine();

        //Pedir tres caliicaciones//
        System.out.println("Ingresar la calificacion de la tarea");
        Double tarea = teclado.nextDouble();

        System.out.println("Ingresar la calificacion de la evaluacion");
        Double evaluacion = teclado.nextDouble();

        System.out.println("Ingresar la calificacion del proyecto");
        Double proyecto = teclado.nextDouble();

        //calcular promedio//
        Double promedio = (tarea + proyecto + evaluacion) / 3;
        System.out.println("el alumno" +nombre+"tiene un promedio de" +promedio);
    }





}
