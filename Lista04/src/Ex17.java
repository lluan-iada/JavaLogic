import java.util.Scanner;

public class Ex17 {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BOLD = "\u001B[1m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_BACKGROUND_YELLOW = "\u001B[103m";



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe um número: ");
        int num = scanner.nextInt();

        if (num % 2 == 0){
            System.out.println(ANSI_RED + ANSI_BACKGROUND_YELLOW + "Este número é par!" + ANSI_RESET);
        } else {
            System.out.println(ANSI_BLUE + ANSI_BOLD + "Esse número é impar!" + ANSI_RESET);
        }
    }
}
