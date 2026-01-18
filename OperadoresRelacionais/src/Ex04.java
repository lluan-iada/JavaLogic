import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o estado do interruptor 1 (0 ou 1) ");
        int interruptor1 = scanner.nextInt();

        System.out.println("Informe o estado do interruptor 2 (0 ou 1 ");
        int interruptor2 = scanner.nextInt();

        boolean luzAcesa;
        luzAcesa = (interruptor1 != interruptor2);

        System.out.println("A luz está acesa? " + luzAcesa);
    }
}
