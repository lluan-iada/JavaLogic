public class Ex03 {
    public static void main(String[] args) {
        int num [] = {10,20,30,40,50,60,70,80};
        int soma = 0;
        for (int i = 0; i < num.length; i++){
            soma += num[i];
        }
        System.out.println("A soma de todos os números da lista é: " + soma);
    }
}
