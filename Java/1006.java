import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      double A = scanner.nextDouble();
      double B = scanner.nextDouble();
      double C = scanner.nextDouble();
      double MEDIA;
      
      MEDIA = (A*2 + B*3 + C*5)/10;
      DecimalFormat formatador = new DecimalFormat("0.0");
      System.out.println("MEDIA = " + formatador.format(MEDIA));
    }
}
