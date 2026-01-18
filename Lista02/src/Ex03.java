import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        System.out.println("Informe o nome do time: ");
        Scanner leitor = new Scanner (System.in);

        String time = leitor.nextLine();

        System.out.println("Quantos títulos esse time tem? ");
        int titulo = leitor.nextInt();

        System.out.format("O time %s tem %d títulos", time, titulo);
    }
}
