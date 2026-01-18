import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Quantas pernas você tem? ");
        int pernas = scanner.nextInt();
        String tipo;

        switch (pernas){
            case 1:
                tipo = "Saci";
                break;
            case 2:
                tipo = "Humano";
                break;
            default:
                tipo = "Bolsonaro";

        }
                System.out.println("Você é um(a): "+ tipo);
    }
}
