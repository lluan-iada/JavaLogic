import java.util.Scanner;

public class Ex19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe um número: ");
        int num = scanner.nextInt();

        int i = 0;
        int cont = 0;

        while (i<num){
            i++;
            if (num%i == 0){
                System.out.println(i);
                cont++;
            }
        } if (cont == 2){
            System.out.println("Ele é primo!");
        }
    }
}


