import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe um número entre 0 e 200: ");
        int num = scanner.nextInt();

        int i = 0;
        while(i<num){
            i++;
            if (i%7 == 0){
                System.out.println(i);
            }
        }
    }
}
