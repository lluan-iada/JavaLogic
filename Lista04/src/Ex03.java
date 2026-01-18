import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe sua nota da AC1: ");
        float n1 = scanner.nextFloat();


        System.out.println("Informe sua nota da AC2: ");
        float n2 = scanner.nextFloat();

        System.out.println("Informe sua nota da AC3: ");
        float n3 = scanner.nextFloat();
        float media = (n1+ n2 + n3)/3;

        System.out.println("Sua média do semestre foi: " + media);
        if (media>9.4){
            System.out.println("Parabéns, você é fora de série!");
        } else if (media >=6 && media <9){
            System.out.println("Tem muito chão pela frente!");
        } else {
            System.out.println("PUTZ, FATALMENTE VOCÊ SERÁ BANIDO!!");
        }

    }
}

