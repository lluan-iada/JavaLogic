import java.util.Scanner;

public class Ex13 {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BOLD = "\u001B[1m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLUE= "\u001B[34m";
    public static final String ANSI_BLACK= "\u001B[40m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o valor dao saldo da sua conta do banco? ");
        double saldo = scanner.nextDouble();
        if (saldo == 0){
            System.out.println(ANSI_BLACK + ANSI_BOLD + "Conta zerada!" + ANSI_RESET);
        } else if (saldo <0){
            System.out.println(ANSI_RED + ANSI_BOLD + "Está devendo!" + ANSI_RESET);
        } else {
            System.out.println(ANSI_BLUE + ANSI_BOLD + "Saldo positivo! :)" + ANSI_RESET);
        }
    }
}
