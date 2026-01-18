import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner (System.in);

        System.out.println("Informe o primeiro número: ");
        int n1 = scanner.nextInt();

        System.out.println("Informe o segundo número: ");
        int n2 = scanner.nextInt();

       int quociente = n1 / n2;
       int resto = n1 % n2;

        System.out.printf("A divisão de %d por %d é: %d%n", n1, n2, quociente);
        System.out.printf("O resto da divisão de %d por %d é: %d%n", n1, n2, resto);
        System.out.println("==== RESULTADO GERAL ====");
        System.out.printf("A divisão de %d por %d é: %d e o resto dessa divisão é: %d", n1, n2, quociente, resto);
    }
}
