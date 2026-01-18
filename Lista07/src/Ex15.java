import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("De quantos em quantos dias o usuário faz musculação? ");
        int dias = scanner.nextInt();

        int i = 0;
        while (i <31){
            if (i%dias == 0){
                System.out.printf("Dia %d - Musculação %n", i );
            } else {
                System.out.printf("Dia %d - Comer, dormir etc %n", i);
            } i++;
        }
    }
}
