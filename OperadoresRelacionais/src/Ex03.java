import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva um número inteiro: ");
        int numero = scanner.nextInt();
        String verificador;

        verificador = (numero%2 == 0)? "par": "impar";

        System.out.println("O número informado é " + verificador);
    }
}
