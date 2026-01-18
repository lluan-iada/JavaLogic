import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        String usuario = "Akita";
        String senha = "145#OnRails";

        System.out.println("Login: ");
        String nomeUsuario = scanner.nextLine();

        System.out.println("Senha: ");
        String senhaUsuario = scanner.nextLine();

        System.out.println("Código de Segurança: ");
        int codigoSeguranca = scanner.nextInt();

        String verificacao = ((nomeUsuario.equals(usuario)) && (senhaUsuario.equals(senha)) || (codigoSeguranca == 9999))?"Acesso Liberado": "Acesso Negado";

        System.out.println(verificacao);

    }
}
