import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args){
        Scanner tipo = new Scanner (System.in);

        System.out.println("Informe o primeiro número: ");
        int n1 = tipo.nextInt();

        System.out.println("Informe o segundo número: ");
        int n2 = tipo.nextInt();

        int soma = n1 + n2;
        int menos = n1 - n2;
        long mult = (long) n1 * n2;
        double div =  (double) n1 / n2;

        System.out.format("A soma entre %d e %d é: %d \n", n1, n2, soma);
        System.out.format("A diferença entre %d e %d é: %d \n", n1, n2, menos);
        System.out.format("O produto entre %d e %d é: %d \n", n1, n2, mult);
        System.out.format("A razão entre %d e %d é: %.1f \n", n1, n2, div);
    }
}
