public class Ex05 {
    public static void main(String[] args) {
        int n [] = {2,46,20,32,14,51,5,3,81,69};
        int par = 0;
        for (int i = 0; i < n.length; i++){
            if (n[i]%2 == 0){
                par++;
            }
        }
            System.out.println("Nessa lista, existem: " + par + " números pares!");
    }
}
