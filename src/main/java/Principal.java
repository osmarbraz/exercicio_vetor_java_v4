
import javax.swing.JOptionPane;

public class Principal {

    //Variáveis
    static int n = 0;
    static int[] numeros = new int[100];

    /**
     * Leitura dos dados do vetor.
     */
    public static void leitura() {
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do vetor (máx 100):"));
        if (n <= 0 || n > 100) {
            System.out.println("Tamanho inválido!");
        } else {
            // Leitura do vetor
            for (int i = 0; i < n; i++) {
                numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor para A[" + i + "]:"));
            }
        }
    }

    /**
     * Menu do programa.
     *
     * @return Um inteiro com a opção escolhida.
     */
    public static int menu() {
        int opcao = Integer.parseInt(JOptionPane.showInputDialog(
                "MENU:\n"
                + "1 - Leitura do vetor\n"
                + "2 - Verificr existência de valor\n"
                + "3 - Mostra posição de valor\n"
                + "4 - Conta ocorrências de valor\n"
                + "5 - Menor valor e posição\n"
                + "6 - Maior valor e posição\n"
                + "7 - Valor central\n"
                + "8 - Produto dos valores\n"
                + "9 - Soma dos positivos\n"
                + "10- Soma dos negativos\n"
                + "11- Soma dos pares\n"
                + "12- Soma dos ímpares\n"
                + "13- Soma total\n"
                + "14- Média\n"
                + "15- Valores maiores que a média\n"
                + "16- Vetor inverso\n"
                + "17- Ordena vetor\n"
                + "18- Mostra vetor\n"
                + "99 - Sair"
        ));
        return opcao;
    }

    public static void main(String[] args) {

        //Variáveis
        int opcao = -1;

        //r
        do {
            opcao = menu();

            switch (opcao) {
                case 1:
                    leitura();
                    break;
                case 2: //a)
                {
                    int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor:"));
                    if (Biblioteca.verificaExistenciaValor(numeros, n, valor)) {
                        System.out.println("O valor " + valor + " existe no vetor.");
                    } else {
                        System.out.println("O valor " + valor + "não existe no vetor.");
                    }
                    break;
                }
                case 3: //b
                {
                    int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor:"));
                    int posicao = Biblioteca.encontraPosicaoValor(numeros, n, valor);
                    if (posicao != -1) {
                        System.out.println("O valor " + valor + " foi encontrado na posição: " + posicao);
                    } else {
                        System.out.println("O valor " + valor + " foi encontrado em nenhuma posição");
                    }
                    break;
                }
                case 4: //c
                {
                    int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor:"));
                    int cont = Biblioteca.contaOcorrenciaoValor(numeros, n, valor);
                    System.out.println("O valor " + valor + " possui " + cont + " ocorrências");
                    break;
                }
                case 5: //d
                {
                    int menor = Biblioteca.encontraMenorValor(numeros, n);
                    System.out.println("O menor valor é " + numeros[menor] + " na posição " + menor);
                    break;
                }
                case 6: //e
                {
                    int maior = Biblioteca.encontraMaiorValor(numeros, n);
                    System.out.println("O maior valor é " + numeros[maior] + " na posição " + maior);
                    break;
                }
                case 7: //f
                {
                    int meio = Biblioteca.mostraValorCentral(numeros, n);
                    System.out.println("Valor central e: " + numeros[meio] + " ná posição " + meio);
                    break;
                }
                case 8: //g
                {
                    long produto = Biblioteca.mostraProduto(numeros, n);
                    System.out.println("Produto do vetor é : " + produto);
                    break;
                }
                case 9: //h
                {
                    int soma = Biblioteca.mostraSomaPositivo(numeros, n);
                    System.out.println("Soma dos valores positivos do vetor: " + soma);
                    break;
                }
                case 10: //i
                {
                    int soma = Biblioteca.retornarSomaNegativo(numeros, n);
                    System.out.println("A soma dos valores negativos do vetor: " + soma);
                    break;
                }
                case 11: //j
                {
                    int soma = Biblioteca.retornarSomaPares(numeros, n);
                    System.out.println("A soma dos valores pares do vetor: " + soma);
                    break;
                }
                case 12: //k
                {
                    int soma = Biblioteca.retornarSomaImpares(numeros, n);
                    System.out.println("A soma dos valores ímpares do vetor: " + soma);
                    break;
                }
                case 13: //l
                    int soma = Biblioteca.retornarSoma(numeros, n);
                    System.out.println("A soma total dos valores do vetor: " + soma);
                    break;

                case 14: //m
                    double media = Biblioteca.retornarMedia(numeros, n);
                    System.out.println("A média aritimética dos valores do vetor: " + media);
                    break;

                case 15: //n
                    Biblioteca.mostraMaioresMedia(numeros, n);
                    break;

                case 16: //o
                    Biblioteca.mostraInverso(numeros, n);
                    break;

                case 17: //p
                   numeros = Biblioteca.ordenarVetor(numeros, n);
                    System.out.println("Vetor ordenado:");
                    for (int i = 0; i < n; i++) {
                        System.out.println(numeros[i]);
                    }
                    break;

                case 18: //q
                    Biblioteca.mostraVetor(numeros, n);
                    break;

                case 99:
                    System.out.println("Encerrando o programa");
                    break;

                default: {
                    System.out.println("Opção inválida");
                    break;
                }
            }
        } while (opcao != 99);
    }
}
