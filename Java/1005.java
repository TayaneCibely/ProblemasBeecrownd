import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      double A = scanner.nextDouble();
      double B = scanner.nextDouble();
      double MEDIA;
      
      MEDIA = (A*3.5 + B*7.5)/11;
      DecimalFormat formatador = new DecimalFormat("0.00000");
      System.out.println("MEDIA = " + formatador.format(MEDIA));
    }
}
