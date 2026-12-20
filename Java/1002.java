import java.util.Scanner;
import java.text.DecimalFormat;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double pi = 3.14159;
        double raio = scanner.nextDouble();
        double A;
        
        A = pi * (raio*raio);
        DecimalFormat formatador = new DecimalFormat("0.0000");
        System.out.println("A=" + formatador.format(A));
        scanner.close();
    }
} 
