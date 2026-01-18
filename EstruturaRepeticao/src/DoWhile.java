import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int cc = 0;
        do {
            System.out.println(cc);
            cc++;
        } while (cc<4);
    }
}
