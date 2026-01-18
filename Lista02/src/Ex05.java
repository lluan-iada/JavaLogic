import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
    System.out.println("Informe sua nota em Matemática: ");
        Scanner leitor = new Scanner(System.in);

        int nota = leitor.nextInt();

        System.out.println("Avó: Muito bem, que neto inteligente, porque tirou uma nota " + nota);
        System.out.println("Mãe: Não fez mais que tua obrigação com essa nota " + nota);
    }
}


