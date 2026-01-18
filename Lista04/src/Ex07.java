import java.util.Scanner;

public class Ex07 {
    // TESTE DE VÁRIAVEIS DE COR DO TIPO ANSI PARA TERMINAL //
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BOLD = "\u001B[1m";
    public static final String ANSI_GREEN = "\u001B[32m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o valor da renda familiar: ");
        double rendaFamiliar = scanner.nextDouble();

        System.out.println("Informe o valor da prestação: ");
        double valorPrestacao = scanner.nextDouble();

        double porcentagem = (valorPrestacao / rendaFamiliar) * 100;

        System.out.printf("A prestação corresponde a %.1f%% da renda familiar.%n", porcentagem);

        if (porcentagem > 30) {
            System.out.println(ANSI_RED + ANSI_BOLD +
                    "Será necessário complementar a renda familiar" +
                    ANSI_RESET);
        }
    }
}