import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantas pessoas vão entrar no carro? ");
        int pessoas = scanner.nextInt();

        for (int i = 1; i <= pessoas; i++) {
            if (i == 1) {
                System.out.printf("Entrou o %dº passageiro (que é o(a) motorista) %n", i);
            } else if (i<=5){
                System.out.printf("Entrou o %dº passageiro %n", i);
            } else {
                System.out.printf("O %dº passageiro terá que esperar! %n", i);
            }
        }
    }
}


