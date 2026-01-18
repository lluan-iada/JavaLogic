import java.util.Arrays;

public class ListaOrdenada {
    public static void main(String[] args) {
        int v [] = {4, 5, 2, 8, 9, 7, 12, 26, 1, -21};
        Arrays.sort(v);
        for (int valor : v){
            System.out.print(valor + ", ");
        }
    }
}
