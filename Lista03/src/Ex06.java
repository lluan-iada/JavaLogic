import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Informe o valor da Avaliação 1: ");
        double av1 = scanner.nextDouble();
        System.out.println("Informe o valor da Avaliação 2: ");
        double av2 = scanner.nextDouble();
        System.out.println("Informe o valor da Avaliação 3: ");
        double av3 = scanner.nextDouble();

        double somaAV = av1 + av2 + av3;
        double media = somaAV / 3;

        System.out.println("==== OLHA A NOTA AÍ ====");
        System.out.println("A soma das três atividades é: " + somaAV);
        System.out.printf("%s, a média das suas avaliações é: %.2f", nome, media);
    }
}
