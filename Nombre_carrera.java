import java.util.Scanner;

public class Nombre_carrera {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nombre;
        String carrera;
        String semestre;
        System.out.print("Ingresa tu nombre: ");
        nombre = entrada.nextLine();
        System.out.print("Ingresa tu carrera: ");
        carrera = entrada.nextLine();

        

        System.out.println("Hola " + nombre + ", tu carrera es " + carrera);
    }
}
