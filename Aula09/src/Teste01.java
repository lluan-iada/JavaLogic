import java.util.Scanner;

public class Teste01 {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe sua nota da AC1: ");
        float n1 = scanner.nextFloat();

        System.out.println("Informe sua nota da AC2: ");
        float n2 = scanner.nextFloat();

        System.out.println("Informe sua nota da AC3: ");
        float n3 = scanner.nextFloat();

        float media = (n1+ n2 + n3)/3;

        System.out.println("Sua média do semestre foi: " + Math.round(media));
        if (media>=9){
            System.out.println("Parabéns, pequeno SPTecher!");
        } else if (media >=6){
            System.out.println("Tem muito chão pela frente!");
        } else {
            System.out.println("PUTZ, FATALMENTE VOCÊ SERÁ BANIDO!!");
        }

    }
}
