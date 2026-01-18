public class NumeroAleatorio {
    public static void main(String[] args) {
        double ale = Math.random();
        int dado = (int) (1 + ale * 20);
        System.out.println("O dado girou: " + dado);
    }
}
