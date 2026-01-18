import java.util.Scanner;

public class Votacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Informe sua data de nascimento: ");
        int dataNas = scanner.nextInt();
        int i = 2026 - dataNas;
        System.out.println("Você tem " + i + " anos");
        if (i <16){
            System.out.println("Não vota!");
        } else if (i <18 || i>=70) {
            System.out.println("Voto não obrigatório");
        } else {
            System.out.println("Votação obrigatória!");
        }
    }
}
