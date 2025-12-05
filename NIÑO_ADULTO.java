
import java.util.Scanner;

public class NIÑO_ADULTO {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int edad;

        System.out.print("Ingresa tu edad: ");
        edad = entrada.nextInt();

        if (edad <= 12) {
            System.out.println("Eres un niño:");

        }
        if (edad >= 13 && edad<=17) {
            System.out.println("Eres un adolecente");
 
        }
        if (edad >= 18) {
            System.out.println("Eres un adulto");

        }
    }
}