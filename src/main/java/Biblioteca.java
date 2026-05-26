
import javax.swing.JOptionPane;

/**
 * Classe biblioteca. 
 */
public class Biblioteca {
    /**
     * Verifica se um valor existe no vetor.
     * @param numeros
     * @param n
     * @param valor
     * @return 
     */
    public static boolean verificaExistenciaValor(int[] numeros, int n, int valor) {        
        for (int i = 0; i < n; i++) {
            if (numeros[i] == valor) {                
                return true;
            }
        }
        return false;
    }

    /**
     * Encontra a posição de um valor
     *
     * @param numeros
     * @param n
     * @param valor
     * @return 
     */
    public static int encontraPosicaoValor(int[] numeros, int n, int valor) {        
        for (int i = 0; i < n; i++) {
            if (numeros[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Conta a ocorrêcia de um valor no vetor.
     *
     * @param numeros
     * @param n
     * @param valor
     * @return 
     */
    public static int contaOcorrenciaoValor(int[] numeros, int n, int valor) {        
        int cont = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] == valor) {
                cont++;
            }
        }        
        return cont;
    }

    /**
     * Encontra o menor valor do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static int encontraMenorValor(int[] numeros, int n) {
        int menor = 0;
        for (int i = 1; i < n; i++) {
            if (numeros[i] < numeros[menor]) {
                menor = i;
            }
        }
        return menor;        
    }

    /**
     * Encontra o maior valor do vetor.
     *
     * @param numeros
     * @param n
      * @return 
     */
    public static int encontraMaiorValor(int[] numeros, int n) {
        int maior = 0;
        for (int i = 1; i < n; i++) {
            if (numeros[i] > numeros[maior]) {
                maior = i;
            }
        }
        return maior;        
    }

    /**
     * Encontra o maior valor do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static int mostraValorCentral(int[] numeros, int n) {
        int meio = -1;
        if ((n % 2 == 0)) {
            meio = (n / 2 - 1);
        } else {
            meio = (n / 2);
        }
        return meio;        
    }

    /**
     * Mostra o produto dos valores do vetor.
     *
     * @param numeros
     * @param n
      * @return 
     */
    public static long mostraProduto(int[] numeros, int n) {
        long produto = 1;
        for (int i = 0; i < n; i++) {
            produto *= numeros[i];
        }
        return produto;        
    }

    /**
     * Mostra a soma dos valores positivos do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static int mostraSomaPositivo(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] > 0) {
                soma += numeros[i];
            }
        }
        return soma;        
    }

    /**
     * Mostra a soma dos valores negativos do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static int retornarSomaNegativo(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] < 0) {
                soma += numeros[i];
            }
        }
        return soma;       
    }

    /**
     * Mostra a soma dos valores pares do vetor.
     *
     * @param numeros
     * @param n
     *  @return 
     */
    public static int retornarSomaPares(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) {
                soma += numeros[i];
            }
        }
        return soma;        
    }

    /**
     * Mostra a soma dos valores ímpares do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static int retornarSomaImpares(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 != 0) {
                soma += numeros[i];
            }
        }
        return soma;        
    }

    /**
     * Mostra a soma dos valores do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static int retornarSoma(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += numeros[i];
        }
        return soma;        
    }

    /**
     * Mostra a média dos valores do vetor.
     *
     * @param numeros
     * @param n
     * @return 
     */
    public static double retornarMedia(int[] numeros, int n) {
        double soma = 0;
        for (int i = 0; i < n; i++) {
            soma += numeros[i];
        }
        double media = soma / n;
        return media;        
    }

    /**
     * Mostra valores maiores que a média dos valores do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraMaioresMedia(int[] numeros, int n) {
        double soma = 0;
        for (int i = 0; i < n; i++) {
            soma += numeros[i];
        }
        double media = soma / n;

        System.out.println("Valores do vetor maiores que a média:");
        for (int i = 0; i < n; i++) {
            if (numeros[i] > media) {
                System.out.println(numeros[i]);
            }
        }
    }

    /**
     * Mostra vetor inverso.
     *
     * @param numeros
     * @param n
     */
    public static void mostraInverso(int[] numeros, int n) {
        System.out.println("Vetor inverso:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }

    /**
     * Ordena o vetor.
     *
     * @param numeros
     * @param n
     */
    public static int[] ordenarVetor(int[] numeros, int n) {
        //Ordena o vetor
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int aux = numeros[i];
                numeros[i] = numeros[j];
                numeros[j] = aux;
            }
        }
        return numeros;
    }

    /**
     * Mostra vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraVetor(int[] numeros, int n) {
        System.out.println("Vetor:");
        for (int i = 0; i < n; i++) {
            System.out.println(numeros[i]);
        }
    }
}
