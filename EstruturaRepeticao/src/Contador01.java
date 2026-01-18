public class Contador01 {
        public static void main(String[] args) {
            // Um laço que conta de 1 até 10
            for (int i = 1; i <= 10; i++) {

                if (i == 5) {
                    System.out.println("Pulei o 5!");
                } else {
                    // Todo o código do programa fica preso aqui dentro do else
                    System.out.println("Número: " + i);
                    System.out.println("Calculando algo com " + i);
                }

            }
        }
    }

