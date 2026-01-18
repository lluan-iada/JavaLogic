import java.util.Locale;

public class IdiomaDoSistema {
    public static void main (String[] args){
        Locale local = Locale.getDefault();
        System.out.println("idioma Padrão do Sistema (Locale): ");
        System.out.println(local.getDisplayLanguage());
    }
}
