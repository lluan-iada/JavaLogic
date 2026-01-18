import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantos depósitos ele fez no banco? ");
        int deposito = scanner.nextInt();

        System.out.println("Qual o valor de cada depósito?" );
        double valor = scanner.nextDouble();

        double total = 0;
        for (int i = 1; i <=deposito; i++){
            total += valor;
            System.out.printf("%dº Mês: R$ %.2f %n", i, total);
        }
        System.out.printf("Total guardado R$ %.2f", total);
    }
}
