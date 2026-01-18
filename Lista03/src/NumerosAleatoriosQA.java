import java.util.Scanner;

public class NumerosAleatoriosQA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- ENTRADA DE DADOS ---
        System.out.println("Informe a posição X da Base: ");
        double baseX = scanner.nextDouble();
        System.out.println("Informe a posição Y da Base: ");
        double baseY = scanner.nextDouble();

        System.out.println("Informe a posição X do Rover: ");
        double roverX = scanner.nextDouble();
        System.out.println("Informe a posição Y do Rover: ");
        double roverY = scanner.nextDouble();

        // --- CÁLCULOS GEOMÉTRICOS ---
        double cateto1 = baseX - roverX;
        double cateto2 = baseY - roverY;
        // Distância física real
        double distanciaReal = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));

        // --- CÁLCULOS LOGÍSTICOS ---
        System.out.println("Quantas baterias o Rover precisa? ");
        int baterias = scanner.nextInt();
        double caixas = Math.ceil((double) baterias / 5);

        // --- CÁLCULOS DE COMBUSTÍVEL ---
        double ale = Math.random();
        // Correção: Multiplicar pela variação (0.3) e somar a base (1.0)
        double fatorVento = 1.0 + (ale * 0.3);

        // Consumo base (10.5) * Fator Vento * Distância
        double totalLitros = distanciaReal * (10.5 * fatorVento);

        // Limpeza de Buffer (Perfeito!)
        scanner.nextLine();

        // --- IDENTIFICAÇÃO ---
        System.out.println("Qual o seu nome? ");
        String nome = scanner.nextLine();

        System.out.println("Qual a sua patente? ");
        String patente = scanner.nextLine();

        // --- RELATÓRIO ---
        System.out.println("\n==== RELATÓRIO DE MISSÃO MARS-2026 ====");
        System.out.printf("Oficial Responsável: %s %s %n", patente, nome);
        System.out.println("---------------------------------------");
        System.out.printf("Distância a percorrer:      %.2f km %n", distanciaReal);
        System.out.printf("Caixas de Baterias:         %.0f caixas %n", caixas);
        System.out.printf("Fator Meteorológico:        %.2f (Vento) %n", fatorVento);
        System.out.printf("Combustível Total Estimado: %.2f Litros %n", totalLitros);
    }
}

