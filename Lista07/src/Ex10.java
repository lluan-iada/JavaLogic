import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe um número para começar a contagem: ");
        int num1 = scanner.nextInt();

        System.out.println("Informe outro número para finalizar a contagem: ");
        int num2 = scanner.nextInt();

        int i = num1 - 1;
        while (i <num2){
            i++;
            if (i%2 == 0){
                System.out.println(i);
            }
        }
    }
}
