import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("O QUE VOCÊ MAIS AMA NA VIDA? ");
        String amor = scanner.nextLine();

        System.out.println("O QUANTO VOCÊ AMA? ");
        int qtdAmor = scanner.nextInt();

        int num = 0;
        while (num < qtdAmor){
            num ++;
            System.out.println(num + " - " + amor + ", eu te amo! Sempre lembre disso!");
        }
    }
}
