import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
                int[] num = new int[5];
                Scanner scanner = new Scanner(System.in);

                for (int i = 0; i < num.length; i++) {
                    System.out.print("Digite o numero " + (i+1) + ": ");
                    num[i] = scanner.nextInt();
                }
                int maior = num[0];

                for (int i = 1; i < num.length; i++) {

                    if ( num[i] > maior ) {
                maior = num[i];
                    }
                }

                System.out.println("O maior número encontrado foi: " + maior);
            }
        }
