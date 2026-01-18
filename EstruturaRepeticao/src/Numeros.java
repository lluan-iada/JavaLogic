import java.util.Scanner;

public class Numeros {
    public static void main(String[] args) {
        int n, s = 0;
        String resp;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Digite um número: ");
            n = scanner.nextInt();
            s+=n;
            System.out.println("Quer continuar? [S/N] ");
            scanner.nextLine();
            resp = scanner.nextLine();
        } while (resp.equals("S"));
        System.out.println("A soma de todos os valores é: " + s);
    }
}
