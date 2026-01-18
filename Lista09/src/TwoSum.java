public class TwoSum {
        public static void main(String[] args) {
            int[] numeros = {2, 11, 15, 7};
            int alvo = 9;

            for (int i = 0; i < numeros.length; i++) {
                for (int j = i + 1; j < numeros.length; j++) {

                    if ( numeros[i] + numeros[j] == alvo ) {
                        System.out.println("Índices: " + i + " e " + j);
                        System.out.println("Valores: " + numeros[i] + " + " + numeros[j]);
                    }
                }
            }
        }
    }

