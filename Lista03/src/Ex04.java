import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== RACHANDO O VALOR DA PIZZA ====");
        System.out.println("Qual o valor da pizza? ");
        double valor = scanner.nextDouble();

        System.out.println("Quantos amigos comeram a pizza? ");
        int amigos = scanner.nextInt();

        double racha = (double)valor/amigos;

        System.out.println("Cada um dos amigos irá pagar R$ " +  racha);
    }
}
