import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        System.out.println("Informe o nome da sua rua: ");
        Scanner leitor = new Scanner(System.in);

        String logradouro = leitor.nextLine();

        System.out.println("Informe o número de sua casa: ");
        String numero = leitor.nextLine();

        System.out.println("Seu logradouro é " + logradouro);
        System.out.println("O número do seu logradouro é " + numero);
    }
}
