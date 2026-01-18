import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o valor da compra: ");
        double valorCompra = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Você é um cliente VIP? ");
        String clienteVip =  scanner.nextLine();
        boolean vip;
        vip = (clienteVip.equalsIgnoreCase("sim"));

        boolean temDesconto = valorCompra >=500 || vip;

        System.out.println("Tem desconto? " + temDesconto);
    }
}
