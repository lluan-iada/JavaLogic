import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String frase = scanner.next();
        int num = 0;
        while (num <7){
            num++;
            System.out.println(num + ". " + frase);
        }
    }
}
