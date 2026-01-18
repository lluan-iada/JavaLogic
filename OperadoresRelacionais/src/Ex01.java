import java.util.Scanner;

public class Ex01 {
    public static void main (String[] args){
        Scanner scanner = new Scanner (System.in);

        System.out.println("Qual a sua idade? ");
        int idade = scanner.nextInt();
        boolean podeDirigir;
        podeDirigir = (idade >= 18);

        System.out.println("Pode dirigir? " + podeDirigir);

    }
}
