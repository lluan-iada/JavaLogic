import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o valor da pizza? ");
        double valorPizza = scanner.nextDouble();

        System.out.println("Quantos amigos irão dividir? ");
        int amigos = scanner.nextInt();
        double valorDividido = valorPizza / amigos;
        System.out.printf("Cada amigo vai pagar R$%.2f pela pizza %n", valorDividido);
        if (valorDividido >20){
            System.out.println("Deu ruim! Pizza muito cara!");
        }
    }
}
