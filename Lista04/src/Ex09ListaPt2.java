import java.util.Scanner;

public class Ex09ListaPt2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe seu peso (em kg): ");
        double peso = scanner.nextDouble();

        System.out.println("Informe sua altura (em metros): ");
        double altura = scanner.nextDouble();

        double imc = peso / (Math.pow(altura, 2));

        if (imc <18.5){
            System.out.println("Você está abaixo do peso!");
        } else if (imc < 25){
            System.out.println("Peso normal");
        } else if (imc < 30){
            System.out.println("Acima do peso");
        } else {
            System.out.println("Cuidado, risco de obesidade");
        }
    }
}
