import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual a sua idade? ");
        int idade = scanner.nextInt();
        if (idade<18){
            System.out.println("Você tem " + idade + " anos, deve pedir autorização para os pais!");
        } else {
            System.out.println("#partiuFesta");
        }
    }
}
