import java.util.Scanner;
public class potencia {
    public static void main(String[] args) {
        Scanner scanner=new  Scanner(System.in);
        System.err.println("Ingrese hasta que numero lo quieres ver potenciado");
        int number=scanner.nextInt();
        String potenciados = " ";


        for (int i = 1; i <= number; i++) {

            potenciados+=i*i+" ";
            
        }

        System.err.println(potenciados);
        scanner.close();

    }
    
}
