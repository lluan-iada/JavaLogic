import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    System.out.println("Informe a posição X da Base: ");
    double baseX = scanner.nextDouble();
    System.out.println("Informe a posição Y da Base: ");
    double baseY = scanner.nextDouble();

    System.out.println("Informe a posição X do Rover: ");
    double roverX = scanner.nextDouble();
    System.out.println("Informe a posição Y do Rover: ");
    double roverY = scanner.nextDouble();

    double cateto1 = baseX - roverX;
    double cateto2 = baseY - roverY;

    double hipotenusa = Math.sqrt(Math.pow(cateto1,2) + Math.pow(cateto2, 2));

        System.out.println("Quantas baterias o Rover precisa? ");
        int baterias =  scanner.nextInt();
        double caixas = Math.ceil((double)baterias / 5);

        double ale = Math.random();
        double vento = 1.0 + (ale * 0.3);

        double consumoCombustivel = vento * 10.5;
        double distancia = hipotenusa * consumoCombustivel;

        scanner.nextLine();

        System.out.println("Qual o seu nome? ");
        String nome = scanner.nextLine();

        System.out.println("Qual a sua patente? ");
        String patente = scanner.nextLine();

        System.out.println("==== ANÁLISE FINAL DO ROVER ====");
        System.out.printf("%s %s %n", patente, nome);
        System.out.println("---------------------------------------");
        System.out.printf("Distância a percorrer: %.2f km %n", hipotenusa);
        System.out.printf("Caixas Necessárias: %.0f caixas %n", caixas);
        System.out.printf("Fator de Aleatório: %.2f (vento) %n", vento);
        System.out.printf("Combustível Total Estimado: %.2f litros %n", distancia);

    }
}
