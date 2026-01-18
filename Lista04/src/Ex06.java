import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual a quantidade de KWh consumida no mês? ");
        double khw = scanner.nextDouble();
        double precoKhw = 0.85;
        double precoFinal = khw * precoKhw;

        System.out.println("Você terá consumiu: " + khw + " KWh nesse mês");
        if (khw < 100){
            precoFinal = precoFinal * 0.9;
            System.out.printf("Você terá que pagar: R$ %.2f", precoFinal);
        }
    }
}
