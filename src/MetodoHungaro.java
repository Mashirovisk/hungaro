import java.util.*;

public class MetodoHungaro {
    public static final String RESET = "\u001B[0m";

    public static final String PRETO = "\u001B[30m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String ROXO = "\u001B[35m";
    public static final String CIANO = "\u001B[36m";
    public static final String BRANCO = "\u001B[37m";

    // Largura padrão para centralizar textos simples e títulos
    public static final int LARGURA_CONSOLE = 120;


    public static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void printCentralizado(String texto) {
        int espacos = (LARGURA_CONSOLE - texto.length()) / 2;
        if (espacos > 0) {
            System.out.print(" ".repeat(espacos));
        }
        System.out.println(texto);
    }

    public static void Gurren() {
        // Desenho integral com espaçamento estático preservado para evitar quebras por ANSI
        System.out.print(VERMELHO +
                "                                                 #                                                    \n" +
                "                                                ###                                                   \n" +
                "                                                ####                                                  \n" +
                "                                                #####                                                 \n" +
                "                                                #######                                               \n" +
                "                                                ########                                              \n" +
                "                                                ##########                                            \n" +
                "                                           #     ##########                                           \n" +
                "                                           #      ###########                                         \n" +
                "                                          ###     #############                                       \n" +
                "                              ##         ####      #############                                      \n" +
                "                              ##        #####       ##############         #                          \n" +
                "                             ###       ######        ##############       ##                          \n" +
                "                            ####      ######          #############      ####                         \n" +
                "                           #####     #######           #############     ####                         \n" +
                "                         #######    ########            #############    #####                        \n" +
                "                       ########     ########             ############    ######                       \n" +
                "                     ##########    ##########           #############    #######                      \n" +
                "                   ###########     ###########          #############    ########                     \n" +
                "                 ############       ############       #############      ########                    \n" +
                "              ###############       ################################       ########                   \n" +
                "             ###############         ##############################        _________                  \n" +
                "           ################            ###########################          __________                \n" +
                "          ################              ########################             __________               \n" +
                "         #################                 #####################              __________              \n" +
                "        #################                    ##################               ___________             \n" +
                "       ##################                     #################               _____________           \n" +
                "       ##################                      ################              _______________          \n" +
                "      ###################                      #################            #################         \n" +
                "      ####################                     ##################          ###################        \n" +
                "      ####################                     ###############################################" + VERMELHO + "        \n" +
                "      #####################                   ################################################" + VERMELHO + "        \n" +
                "      ######################                  #################################################" + VERMELHO + "       \n" +
                "      ########################              ##################################################" + VERMELHO + "        \n" +
                "       #########################          ####################################################" + VERMELHO + "        \n" +
                "        ######################################################################################    " + PRETO + "@@@@" + VERMELHO + "\n" +
                "         #################################################################################### " + PRETO + "@@@@@@" + VERMELHO + "  \n" +
                "          ################################################################################" + PRETO + "%%@@@@@@@" + VERMELHO + "   \n" +
                "" + PRETO + "@@@@@" + VERMELHO + "    ############################################################################" + PRETO + "%@@@@@@@@@" + VERMELHO + "     \n" +
                "  " + PRETO + "@@@@@@@@" + VERMELHO + " ######################################################################" + PRETO + "%@@@@@@@@@@@@" + VERMELHO + "      \n" +
                "    " + PRETO + "@@@@@@@@@@" + VERMELHO + "###############################################################" + PRETO + "%@@@@@@@@@@@@@@" + VERMELHO + "        \n" +
                "      " + PRETO + "@@@@@@@@@@@@@" + VERMELHO + "######################################################" + PRETO + "%@@@@@@@@@@@@@@@@" + VERMELHO + "          \n" +
                "         " + PRETO + "@@@@@@@@@@@@@@%" + VERMELHO + "##############################################" + PRETO + "@@@@@@@@@@@@@@@@@@" + VERMELHO + "            \n" +
                "           " + PRETO + "@@@@@@@@@@@@@@@@@%" + VERMELHO + "#####################################" + PRETO + "%@@@@@@@@@@@@@@@@@@@@" + VERMELHO + "             \n" +
                "             " + PRETO + "@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "############################" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@" + VERMELHO + "               \n" +
                "               " + PRETO + "@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "###################" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "                \n" +
                "               ##" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "##########" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "##                \n" +
                "              #####" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "##" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "#####               \n" +
                "            ##########" + PRETO + "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "#########             \n" +
                "          ##############" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@%" + VERMELHO + "#############           \n" +
                "          ################" + PRETO + "%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@█" + VERMELHO + "##############            \n" +
                "           ##################" + PRETO + "@@@@@@@@@@@@@@@@@@@@%%@@@@@@@@@@@@@@@@@@@@█" + VERMELHO + "################            \n" +
                "            ###################" + PRETO + "@@@@@@@@@@@@@@@" + VERMELHO + "%######" + PRETO + "%@@@@@@@@@@@@@@@@" + VERMELHO + "Camp#################             \n" +
                "            #####################" + PRETO + "%@@@@@@@@@@" + VERMELHO + "#############" + PRETO + "@@@@@@@@@@@" + VERMELHO + "##################              \n" +
                "              #####################" + PRETO + "%@@@@@%" + VERMELHO + "#######  #########" + PRETO + "@@@@@@" + VERMELHO + "###################               \n" +
                "               #######################%_________    ___________%####################                \n" +
                "                  ############################  ####  ############################                  \n" +
                "                    ####       ####################################        ####                     \n" +
                "                                 #################################                                  \n" +
                "                                 #################################                                  \n" +
                "                                 #################################                                  \n" +
                "                               ####################################                                 \n" +
                "                            ############################  ###########                               \n" +
                "                             ##########     ###########      ##########                             \n" +
                "                             _________      ___________      __________                             \n" +
                "                                ______      ###########       #######                               \n" +
                "                                           #############                                            \n" +
                "                                             ###########                                            \n" + RESET);
    }

    public static void titulo(String texto) {
        System.out.println();
        int espacos = (LARGURA_CONSOLE - texto.length()) / 2;

        System.out.println(AZUL + "═".repeat(LARGURA_CONSOLE) + RESET);
        System.out.println(VERDE + " ".repeat(Math.max(0, espacos)) + texto + RESET);
        System.out.println(AZUL + "═".repeat(LARGURA_CONSOLE) + RESET);
    }

    public static void subtitulo(String texto) {
        System.out.println();
        int espacos = (LARGURA_CONSOLE - texto.length()) / 2;

        System.out.println(AMARELO + "-".repeat(LARGURA_CONSOLE) + RESET);
        System.out.println(CIANO + " ".repeat(Math.max(0, espacos)) + texto + RESET);
        System.out.println(AMARELO + "-".repeat(LARGURA_CONSOLE) + RESET);
    }

    static Scanner sc = new Scanner(System.in);

    static class Cobertura {
        boolean[] linhas;
        boolean[] colunas;
        int quantidade;

        Cobertura(int n) {
            linhas = new boolean[n];
            colunas = new boolean[n];
        }
    }

    public static void imprimirMatriz(String titulo, int[][] m) {
        int tamCelula = 6;
        int larguraMatriz = m[0].length * tamCelula;
        int espacosMargem = (LARGURA_CONSOLE - larguraMatriz) / 2;
        String margem = " ".repeat(Math.max(0, espacosMargem));

        System.out.println("\n" + margem + "===== " + titulo + " =====");
        for (int[] linha : m) {
            System.out.print(margem);
            for (int v : linha) {
                if (v == 0)
                    System.out.printf("%6s", "0\u0336");
                else
                    System.out.printf("%6d", v);
            }
            System.out.println();
        }
    }

    public static int[][] ajustarQuadrada(int[][] matriz, int linhas, int colunas) {
        int n = Math.max(linhas, colunas);
        int[][] nova = new int[n][n];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                nova[i][j] = matriz[i][j];
            }
        }
        return nova;
    }

    public static void reduzirLinhas(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            int min = m[i][0];
            for (int j = 1; j < m.length; j++)
                min = Math.min(min, m[i][j]);

            for (int j = 0; j < m.length; j++)
                m[i][j] -= min;
        }
    }

    public static void reduzirColunas(int[][] m) {
        for (int j = 0; j < m.length; j++) {
            int min = m[0][j];

            for (int i = 1; i < m.length; i++)
                min = Math.min(min, m[i][j]);

            for (int i = 0; i < m.length; i++)
                m[i][j] -= min;
        }
    }


    static boolean dfs(int linha,
                       int[][] matriz,
                       boolean[] visitado,
                       int[] matchColuna) {

        int n = matriz.length;

        for (int j = 0; j < n; j++) {

            if (matriz[linha][j] == 0 && !visitado[j]) {

                visitado[j] = true;

                if (matchColuna[j] == -1 ||
                        dfs(matchColuna[j], matriz,
                                visitado, matchColuna)) {

                    matchColuna[j] = linha;
                    return true;
                }
            }
        }

        return false;
    }








    public static Cobertura cobrirZeros(int[][] matriz) {

        int n = matriz.length;

        int[] matchColuna = new int[n];
        Arrays.fill(matchColuna, -1);

        int matching = 0;

        for (int linha = 0; linha < n; linha++) {

            boolean[] visitado = new boolean[n];

            if (dfs(linha, matriz, visitado, matchColuna)) {
                matching++;
            }
        }

        int[] matchLinha = new int[n];
        Arrays.fill(matchLinha, -1);

        for (int col = 0; col < n; col++) {
            if (matchColuna[col] != -1) {
                matchLinha[matchColuna[col]] = col;
            }
        }

        boolean[] linhaMarcada = new boolean[n];
        boolean[] colunaMarcada = new boolean[n];

        Queue<Integer> fila = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (matchLinha[i] == -1) {

                linhaMarcada[i] = true;
                fila.add(i);
            }
        }

        while (!fila.isEmpty()) {

            int linha = fila.poll();

            for (int col = 0; col < n; col++) {

                if (matriz[linha][col] == 0 &&
                        !colunaMarcada[col]) {

                    colunaMarcada[col] = true;

                    int linhaEmp = matchColuna[col];

                    if (linhaEmp != -1 &&
                            !linhaMarcada[linhaEmp]) {

                        linhaMarcada[linhaEmp] = true;
                        fila.add(linhaEmp);
                    }
                }
            }
        }

        Cobertura c = new Cobertura(n);

        for (int i = 0; i < n; i++) {

            c.linhas[i] = !linhaMarcada[i];

            if (c.linhas[i])
                c.quantidade++;
        }

        for (int j = 0; j < n; j++) {

            c.colunas[j] = colunaMarcada[j];

            if (c.colunas[j])
                c.quantidade++;
        }

        return c;
    }

    public static int menorNaoCoberto(int[][] m, boolean[] linhas, boolean[] colunas) {
        int menor = Integer.MAX_VALUE;
        for (int i = 0; i < m.length; i++) {
            if (!linhas[i]) {
                for (int j = 0; j < m.length; j++) {
                    if (!colunas[j]) {
                        menor = Math.min(menor, m[i][j]);
                    }
                }
            }
        }
        return menor;
    }

    public static void ajustarMatriz(int[][] m, boolean[] linhas, boolean[] colunas) {
        int menor = menorNaoCoberto(m, linhas, colunas);
        int espacos = (LARGURA_CONSOLE - 30) / 2;
        System.out.println(" ".repeat(Math.max(0, espacos)) + "Menor valor não coberto = " + menor);

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                if (!linhas[i] && !colunas[j]) {
                    m[i][j] -= menor;
                } else if (linhas[i] && colunas[j]) {
                    m[i][j] += menor;
                }
            }
        }
    }

    public static int[] resolverOtimo(int[][] original) {
        int n = original.length;
        int[] u = new int[n + 1];
        int[] v = new int[n + 1];
        int[] p = new int[n + 1];
        int[] way = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            p[0] = i;
            int j0 = 0;
            int[] minv = new int[n + 1];
            boolean[] used = new boolean[n + 1];
            Arrays.fill(minv, Integer.MAX_VALUE);

            do {
                used[j0] = true;
                int i0 = p[j0];
                int delta = Integer.MAX_VALUE;
                int j1 = 0;

                for (int j = 1; j <= n; j++) {
                    if (!used[j]) {
                        int cur = original[i0 - 1][j - 1] - u[i0] - v[j];
                        if (cur < minv[j]) {
                            minv[j] = cur;
                            way[j] = j0;
                        }
                        if (minv[j] < delta) {
                            delta = minv[j];
                            j1 = j;
                        }
                    }
                }

                for (int j = 0; j <= n; j++) {
                    if (used[j]) {
                        u[p[j]] += delta;
                        v[j] -= delta;
                    } else {
                        minv[j] -= delta;
                    }
                }
                j0 = j1;
            } while (p[j0] != 0);

            do {
                int j1 = way[j0];
                p[j0] = p[j1];
                j0 = j1;
            } while (j0 != 0);
        }

        int[] atribuicao = new int[n];
        for (int j = 1; j <= n; j++) {
            atribuicao[p[j] - 1] = j - 1;
        }
        return atribuicao;
    }


    public static int[][] converterMaximoParaMinimo(int[][] matriz) {
        int maior = matriz[0][0];
        for (int[] linha : matriz) {
            for (int valor : linha) {
                maior = Math.max(maior, valor);
            }
        }

        int[][] nova = new int[matriz.length][matriz[0].length];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                nova[i][j] = maior - matriz[i][j];
            }
        }
        return nova;
    }

    public static int encontrarMaior(int[][] matriz) {
        int maior = matriz[0][0];

        for (int[] linha : matriz) {
            for (int valor : linha) {
                if (valor > maior) {
                    maior = valor;
                }
            }
        }
        return maior;
    }

    public static void main(String[] args) {
        limparTela();
        Gurren();
        titulo("METODO HUNGARO");
        while (true) {
            try {
                printCentralizado("1 - Minimizar custo");
                printCentralizado("2 - Maximizar ganho");

                int margemInput = (LARGURA_CONSOLE - 15) / 2;
                System.out.print(" ".repeat(Math.max(0, margemInput)) + "Escolha: ");
                int opcao = sc.nextInt();

                if (opcao != 1 && opcao != 2) {
                    printCentralizado("Erro: escolha apenas 1 ou 2.");
                    continue;
                }
                System.out.print(" ".repeat(Math.max(0, margemInput)) + "Linhas: ");
                int linhas = sc.nextInt();

                System.out.print(" ".repeat(Math.max(0, margemInput)) + "Colunas: ");
                int colunas = sc.nextInt();

                if (linhas <= 0 || colunas <= 0) {
                    printCentralizado("Erro: linhas e colunas devem ser maiores que zero.");
                    continue;
                }

                int[][] matriz = new int[linhas][colunas];
                printCentralizado("Digite os valores da matriz (por linha):");

                for (int i = 0; i < linhas; i++) {
                    for (int j = 0; j < colunas; j++) {
                        matriz[i][j] = sc.nextInt();
                    }
                }

                imprimirMatriz("MATRIZ ORIGINAL", matriz);

                int[][] quadrada = ajustarQuadrada(matriz, linhas, colunas);
                imprimirMatriz("MATRIZ AJUSTADA", quadrada);

                int[][] matrizResolucao;

                if (opcao == 1) {
                    matrizResolucao = quadrada;
                } else {
                    matrizResolucao = converterMaximoParaMinimo(quadrada);

                    printCentralizado("Maior valor da matriz = " + encontrarMaior(quadrada));
                    printCentralizado("Conversao: novo_valor = maior_valor - valor_original");

                    imprimirMatriz("MATRIZ CONVERTIDA PARA MAXIMIZACAO", matrizResolucao);
                }


                int[][] trabalho = new int[quadrada.length][quadrada.length];
                for (int i = 0; i < quadrada.length; i++) {
                    trabalho[i] = matrizResolucao[i].clone();
                }

                reduzirLinhas(trabalho);
                imprimirMatriz("REDUCAO DAS LINHAS", trabalho);

                reduzirColunas(trabalho);
                imprimirMatriz("REDUCAO DAS COLUNAS", trabalho);

                Cobertura cobertura;

                do {
                    cobertura = cobrirZeros(trabalho);
                    subtitulo("COBERTURA DOS ZEROS");

                    StringBuilder sbLinhas = new StringBuilder("Linhas: ");
                    for (int i = 0; i < trabalho.length; i++)
                        if (cobertura.linhas[i]) sbLinhas.append("L").append(i + 1).append(" ");
                    printCentralizado(sbLinhas.toString());

                    StringBuilder sbColunas = new StringBuilder("Colunas: ");
                    for (int j = 0; j < trabalho.length; j++)
                        if (cobertura.colunas[j]) sbColunas.append("C").append(j + 1).append(" ");
                    printCentralizado(sbColunas.toString());

                    printCentralizado("Total = " + cobertura.quantidade);

                    if (cobertura.quantidade < trabalho.length) {
                        ajustarMatriz(trabalho, cobertura.linhas, cobertura.colunas);
                        imprimirMatriz("MATRIZ APOS AJUSTE", trabalho);
                    }

                } while (cobertura.quantidade < trabalho.length);

                int[] resultado = resolverOtimo(matrizResolucao);
                int custo = 0;

                titulo("ATRIBUICAO OTIMA");
                StringBuilder soma = new StringBuilder();

                for (int i = 0; i < linhas; i++) {
                    if (resultado[i] < colunas) {
                        int valor = quadrada[i][resultado[i]];
                        String textoLinha = String.format("Linha %-2d -> Coluna %-2d | Valor = %d", i + 1, resultado[i] + 1, valor);
                        printCentralizado(textoLinha);

                        custo += valor;
                        soma.append(valor);
                        if (i < linhas - 1) {
                            soma.append(" + ");
                        }
                    }
                }

                System.out.println();
                printCentralizado("Soma dos valores escolhidos:");
                printCentralizado(soma + " = " + custo);

                titulo("RELATORIO FINAL");
                printCentralizado("Problema........: " +
                        (opcao == 1 ? "Minimizacao de Custos" : "Maximizacao de Ganhos"));

                printCentralizado("Matriz Original.: " +
                        linhas + " x " + colunas);

                printCentralizado("Matriz Utilizada: " +
                        quadrada.length + " x " + quadrada.length);

                printCentralizado("Atribuicoes.....: " +
                        quadrada.length);

                printCentralizado("Metodo..........: Metodo Hungaro");

                printCentralizado("");

                printCentralizado((opcao == 1 ?
                        "CUSTO MINIMO....: " :
                        "GANHO MAXIMO....: ") + custo);

                String resp;
                while (true) {
                    System.out.print(" ".repeat(Math.max(0, margemInput)) + "Deseja resolver outra matriz? (S/N): ");
                    resp = sc.next().trim();
                    if (resp.equalsIgnoreCase("S") || resp.equalsIgnoreCase("N")) {
                        break;
                    }
                    printCentralizado("Erro: digite apenas S ou N.");
                }

                if (resp.equalsIgnoreCase("N")) {
                    printCentralizado("Programa encerrado.");
                    break;
                }

            } catch (InputMismatchException e) {
                printCentralizado("Erro: Digite apenas números inteiros.");
                sc.nextLine();
            }
        }
    }
}
