import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantas voltas um carro dará numa corrida: ");
        int voltas = scanner.nextInt();

        int num = 0;
        while (num < voltas){
            num++;
            System.out.printf(" Carro dando a %dª volta %n", num);
            if (num == voltas){
                System.out.println("Corrida finalizada!");
            }
        }
    }
}
