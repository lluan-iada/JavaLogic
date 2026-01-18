import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);

        System.out.println("Informe sua idade: ");
        int idade = scanner.nextInt();

        int male = 70 - idade;
        int female = 60 - idade;

        System.out.printf("Caso seja Homem, faltam %d para se aposentar %n", male);
        System.out.printf("Caso seja mulher, faltam %d para se aposentar %n", female);
    }
}
