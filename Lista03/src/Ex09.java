import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o total de caixas? ");
        int caixas = scanner.nextInt();

        System.out.println("Qual a capacidade do caminhão? ");
        int capacidade = scanner.nextInt();

        double qtdCaminhao = Math.ceil((double)caixas/capacidade);

        System.out.printf("Precisaremos de %.2f caminhões para transportar a mercadoria", qtdCaminhao);
    }
}
