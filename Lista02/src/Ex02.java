import java.util.Scanner;

public class Ex02 {
    public static void main (String[] args){
        System.out.println("Informe seu peso: ");
        Scanner peso = new Scanner (System.in);
        double weight = peso.nextDouble();

        System.out.println("Informe sua altura (em cm): ");
        Scanner altura = new Scanner(System.in);
        int heigth = altura.nextInt();

        System.out.format("Você pesa %.2f kg e tem %d cm de altura", weight, heigth);

    }
}
