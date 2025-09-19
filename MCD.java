
import java.util.Scanner;

public class MCD {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el perimer numero");
        int n1 = scanner.nextInt();
        System.out.println("Ingrese el segundo numero");
        int n2 = scanner.nextInt();


        while (n2!=0) {

            int resisduo = n1 % n2;
            n1 = n2;
            n2 = resisduo;

        }

        System.err.println("El MCD es " + n1);
        scanner.close();
        

    }

}
