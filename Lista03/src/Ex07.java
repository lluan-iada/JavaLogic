import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe a sua nota da Continuada: ");
        double cont = scanner.nextDouble();

        System.out.println("Informe a sua nota da Semestral: ");
        double semestre = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Informe o seu nome: ");
        String nome = scanner.nextLine();

        double totalCont = 0.4 * cont;
        double totalSemestre = 0.6 * semestre;
        double totalGeral =  totalSemestre + totalCont;

        System.out.printf("A média de %s será de %.2f", nome, totalGeral);

    }
}
