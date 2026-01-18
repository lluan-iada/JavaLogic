import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        double precos [] = new double [6];
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < precos.length; i++) {
            System.out.println("Digite o preço do produto: " + (i + 1));
            precos[i] = scanner.nextDouble();
        }

            double maisCaro = precos[0];
            double maisBarato = precos[0];

            for (int i = 1; i < precos.length; i++){
                if (precos[i] > maisCaro){
                    maisCaro = precos[i];
                }
                if (precos[i] < maisBarato){
                    maisBarato = precos[i];
            }
            }
            System.out.println("O produto mais caro custa: R$ " + maisCaro );
            System.out.println("O produto mais barato custa: R$ " + maisBarato );
        }
    }

