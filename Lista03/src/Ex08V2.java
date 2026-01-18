import java.util.Scanner;

public class Ex08V2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o comprimento do terreno: ");
        double cateto1 = scanner.nextDouble();

        System.out.println("Informe a largura do terreno: ");
        double cateto2 = scanner.nextDouble();

        double hipotenusa = Math.hypot(cateto1, cateto2);
        double economia = (cateto1 + cateto2) - hipotenusa;

        System.out.printf("A economia foi de %.2f metros", economia);
    }
}
