import java.util.Scanner;

public class Ex18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Informe um número entre 0 e 100: ");
        int num = scanner.nextInt();

        int i = 0;
        while (i<num){
            i++;
            if (num%i == 0){
                System.out.println(i);
            }
        }
    }
}
