import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        String nomes [] = {"Ana", "Bruno", "Carlos", "Diana", "Edu"};
        boolean achou = false;

        Scanner scanner =  new Scanner(System.in);
        System.out.println("Informe um nome para buscar: ");
        String nome = scanner.nextLine();

        for (int i =0; i < nomes.length; i++) {
            if (nomes[i].contains(nome)) {
                achou = true;
                break;
            }
        }
        if(achou) {
                System.out.println("O nome informado existe na lista!");
            } else {
                System.out.println("Tente novamente");
            }
        }
    }

