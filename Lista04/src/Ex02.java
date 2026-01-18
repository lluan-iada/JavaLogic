import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantas latinhas você toma por dia? ");
        int latinha = scanner.nextInt();
        int qtdAno = latinha * 365;

        System.out.println("Você consome " + qtdAno + " por ano!");
        if (qtdAno >= 500){
            System.out.println("Cuidado com a diabetes!");
        }
    }
}
