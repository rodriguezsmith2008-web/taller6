import java.util.Scanner;

public class Frase {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la frase");

        String frase = scanner.nextLine();
        String resultado = "";
        String palabra = "";


        for (int i = 0; i < frase.length(); i++) {


            if (frase.charAt(i)!= ' ') {
         
                palabra = frase.charAt(i) + palabra;
            } else {

                resultado += palabra +" " ;
                palabra = "";
            }
        }

        resultado += palabra;

        System.out.println(resultado);
        scanner.close();
    }
}
