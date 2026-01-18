import java.util.Scanner;

public class Ex20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe um número entre 10 e 500: ");
        int num = scanner.nextInt();
        if (num<10 || num >500){
            System.out.println("Informe um número válido!");
        } else {
            int i = 0;
            int cont = 0;
            while(i<num){
                i++;
                if (i%2 == 0){
                    System.out.println(i);
                    cont += i;
                }
            }
            System.out.println("Soma dos pares: " + cont);
        }
    }
}
