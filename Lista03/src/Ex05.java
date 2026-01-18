import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o valor da passagem? ");
        double pass = scanner.nextDouble();

        System.out.println("Quantas viagens você fará por mês? ");
        int days = scanner.nextInt();

        double valorMeia = pass / 2;
        double totalNormal = pass * days;
        double totalEstudante = valorMeia * days;
        double desconto = totalNormal - totalEstudante;

        System.out.printf("Você economizará R$ %.2f por mês", desconto);
    }
}
