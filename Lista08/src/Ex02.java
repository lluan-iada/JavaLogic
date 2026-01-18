import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantas pessoas vão entrar no carro? ");
        int pessoas = scanner.nextInt();

        System.out.println("Qual a capacidade de pessoas que o carro suporta? ");
        int capacidade = scanner.nextInt();

        if (pessoas >= 1) {
            System.out.println("Entrou o 1º passageiro (que é o(a) motorista)");
        }
            for (int i = 2; i <= pessoas; i++) {
                if (i<=capacidade){
                    System.out.printf("Entrou o %dº passageiro %n", i);
            } else {
                    System.out.printf("O %dº passageiro terá que esperar! %n", i);
                }
            }
    }
}



