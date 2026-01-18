import java.sql.SQLOutput;

public class DiasMes {
    public static void main(String[] args) {
        String mes[] = {"Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez"};
        int total[] = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        System.out.println("===== QUANTOS DIAS TEM CADA MÊS =====");
        System.out.println("-------------------------------------");

        for (int i = 0; i <= mes.length - 1; i++) {
            System.out.println(mes[i] + " tem " + total[i] + " dias.");
        }
    }
}