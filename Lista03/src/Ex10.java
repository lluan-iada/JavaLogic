import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o valor de a: ");
        double a =  scanner.nextDouble();

        System.out.println("Informe o valor de b: ");
        double b =  scanner.nextDouble();

        System.out.println("Informe o valor de c: ");
        double c =  scanner.nextDouble();

        double delta = Math.pow(b, 2) - (4 * a * c);
        double x1 = (-b + Math.sqrt(delta)) / (2 * a);
        double x2 = (-b - Math.sqrt(delta)) / (2 * a);

        System.out.printf("Delta: %.2f%n", delta);
        System.out.printf("X1: %.2f%n", x1);
        System.out.printf("X2: %.2f%n", x2);
    }
}
