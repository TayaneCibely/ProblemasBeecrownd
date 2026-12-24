import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      String name = scanner.nextLine();
      double salary = scanner.nextDouble();
      double sales = scanner.nextDouble();
      double SALARY_END;
      
      SALARY_END = (salary + (sales*0.15));
      DecimalFormat formatador = new DecimalFormat("0.00");
      System.out.println("TOTAL = R$ "+ formatador.format(SALARY_END));
    }
}
