import java.util.Scanner;

public class Ex01 {
    public static void main (String[] args){
        System.out.println("Informe sua cidade Natal: ");
        Scanner cidade = new Scanner(System.in);
        String city = cidade.nextLine();

        System.out.println("Informe o ano de seu nascimento: ");
        Scanner ano = new Scanner(System.in);
        int year = ano.nextInt();

        System.out.format("Você nasceu na cidade de %s em %d", city, year);
    }
}
