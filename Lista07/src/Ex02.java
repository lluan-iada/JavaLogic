import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma frase: ");
        String frase = scanner.nextLine();
        int num = 0;
        while (num <7){
            num++;
            System.out.println(num + " - " + frase);
        }
    }
}
