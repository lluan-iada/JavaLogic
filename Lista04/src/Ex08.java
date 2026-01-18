import java.util.Scanner;

public class Ex08 {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BOLD = "\u001B[1m";
    public static final String ANSI_RED = "\u001B[31m";

    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        System.out.println("Informe o saldo de sua conta: ");
        double valorConta = scanner.nextDouble();

        System.out.println("Informe o valor do saque que deseja fazer: ");
        double valorSaque = scanner.nextDouble();
        double valorRestante = valorConta - valorSaque;
        System.out.println("Você retirou R$ " + valorSaque + " de sua conta");
        String mensagem = "O saldo atual da conta corrente é R$ ";

        if (valorRestante <0){
            System.out.println(ANSI_RED + ANSI_BOLD + mensagem + valorRestante + ANSI_RESET);
        } else {
            System.out.println(mensagem + valorRestante);
        }
    }
}
