import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int codigo_1 = scanner.nextInt();
      int qtd_1 = scanner.nextInt();
      float preco_1 = scanner.nextFloat();

      int codigo_2 = scanner.nextInt();
      int qtd_2 = scanner.nextInt();
      float preco_2 = scanner.nextFloat();
      double valor_pagar;
      
      valor_pagar = (qtd_1 * preco_1) + (qtd_2 * preco_2);
      DecimalFormat formatador = new DecimalFormat("0.00");
      System.out.println("VALOR A PAGAR: R$ "+ formatador.format(valor_pagar));
    }
}
