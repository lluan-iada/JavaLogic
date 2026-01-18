import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String frutas [] = {"uva", "maça", "banana", "morango", "abacaxi"};

        System.out.println("--- CAÇA ÀS FRUTAS ---");
        System.out.print("Digite o nome de uma fruta: ");
        String busca = scanner.nextLine();

        boolean encontrou = false;
        for (String fruta : frutas) {
            if (fruta.equalsIgnoreCase(busca)) {
                encontrou = true;
                break;
            }
        }

        if (encontrou) {
            System.out.println("A fruta " + busca + " existe na lista.");
        } else {
            System.out.println("Não existe a fruta " + busca + " na lista.");
        }
    }
    }

