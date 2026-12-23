import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int NUMBER = scanner.nextInt();
      int horas = scanner.nextInt();
      float valor_hora = scanner.nextFloat();
      float SALARY;
      
      SALARY = (horas*valor_hora);
      System.out.println("NUMBER = "+ NUMBER);
      DecimalFormat formatador = new DecimalFormat("0.00");
      System.out.println("SALARY = U$ "+ formatador.format(SALARY));
    }
}
