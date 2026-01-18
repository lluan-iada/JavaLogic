public class Ex04 {
    public static void main(String[] args) {
        int num [] = {1, 5, 2, 8, 3, 10, 4};
        for (int i = 0; i < num.length; i++){
            if (num[i] < 5){
                num[i] = 0;
            }
            System.out.println(num[i]);
        }
    }
}
