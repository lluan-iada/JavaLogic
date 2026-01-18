public class Ex06 {
    public static void main(String[] args) {
        int num = 0;
        while (num < 30){
            num ++;
            if (num == 3 || num == 4 || num == 7 || num == 10 || num == 12 ){
                continue;
            }
                System.out.println(num);
        }
    }
}
