
import java.util.Scanner;

public class ContadordeN {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.err.println("Ingrese el numero");
        int numero = scanner.nextInt();
        int par = 0;
        int impar = 0;
        int cero = 0;

        while (numero != 0) {

            int digito = numero % 10;
            if ( digito == 0) {

                cero++;
                
            } else if (digito % 2 == 0) {

                 par++;

            } else {

                impar++;

            }

            numero=numero/10;

            
        }

        System.out.println("par"+par+"\nimpar"+impar+"\nceros"+cero);

    }
}
