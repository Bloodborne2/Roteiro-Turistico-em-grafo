import java.util.*;

public class Main {
    private static Grafo grafo = new Grafo();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarMapa();
        executarInterface();
    }

    private static void inicializarMapa() {
        // criar vértices
        Vertice praca = new Vertice("Praça Tiradentes");
        Vertice museu = new Vertice("Museu da Inconfidência");
        Vertice saoFrancisco = new Vertice("Igreja São Francisco de Assis");
        Vertice doCarmo = new Vertice("Igreja do Carmo");
        Vertice basilica = new Vertice("Basílica do Pilar");
        Vertice casaContos = new Vertice("Museu Casa dos Contos");
        Vertice rosario = new Vertice("Igreja do Rosário");
        Vertice antonioDias = new Vertice("Bairro Antônio Dias");
        Vertice mirante = new Vertice("Mirante das Lajes");
        Vertice mina = new Vertice("Mina do Chico Rei");

        // adicionar ao grafo
        for (Vertice v : Arrays.asList(praca, museu, saoFrancisco, doCarmo, basilica, casaContos, rosario, antonioDias, mirante, mina)) {
            grafo.adicionarVertice(v);
        }

        // arestas (bidirecionais)
        conectar(praca, museu, 0.05, "Rua Direita");
        conectar(praca, saoFrancisco, 0.15, "Rua São José");
        conectar(saoFrancisco, doCarmo, 0.12, "Largo do Coimbra");
        conectar(praca, casaContos, 0.08, "Rua Getúlio Vargas");
        conectar(praca, rosario, 0.2, "Rua Direita - continuação");
        conectar(praca, basilica, 0.3, "Rua Teixeira Amaral");
        conectar(basilica, casaContos, 0.1, "Rua São João");
        conectar(antonioDias, rosario, 0.7, "Rua Antônio Dias");
        conectar(mirante, basilica, 1.2, "Estrada do Mirante");
        conectar(mina, mirante, 0.9, "Trilha da Mina");
        conectar(mina, antonioDias, 1.6, "Caminho da Mina");
        // outras conexões plausíveis
        conectar(doCarmo, casaContos, 0.25, "Rua do Carmo - ligação");
        conectar(saoFrancisco, casaContos, 0.18, "Rua Cruz");
    }

    private static void conectar(Vertice a, Vertice b, double km, String rua) {
        a.addAresta(b, km, rua);
        b.addAresta(a, km, rua);
    }

    private static void executarInterface() {
        System.out.println("=== Guia de Passeios - Ouro Preto ===");
        List<String> nomes = new ArrayList<>();
        for (Vertice v : grafo.getVertices()) nomes.add(v.getNome());

        System.out.println("Lista de pontos:");
        int idx = 1;
        for (String n : nomes) {
            System.out.printf("%d) %s\n", idx++, n);
        }

        System.out.print("Escolha o ponto de partida (número): ");
        int partidaIdx = lerEscolha(1, nomes.size()) - 1;
        String partida = nomes.get(partidaIdx);

        List<String> pontosParaVisitar = new ArrayList<>();
        while (true) {
            System.out.print("Escolha um destino a adicionar (ou 0 para terminar): ");
            int escolha = lerEscolha(0, nomes.size());
            if (escolha == 0) break;
            String selecionado = nomes.get(escolha - 1);
            if (pontosParaVisitar.contains(selecionado)) {
                System.out.println("⚠️ Esse ponto já foi selecionado. Escolha outro.");
            } else {
                pontosParaVisitar.add(selecionado);
            }
        }

        if (pontosParaVisitar.isEmpty()) {
            System.out.println("Nenhum destino selecionado. Encerrando.");
            return;
        }

        System.out.print("Deseja retornar ao ponto inicial para fechar o circuito? (s/n): ");
        String fechar = scanner.nextLine().trim();
        if (fechar.equalsIgnoreCase("s")) {
            pontosParaVisitar.add(partida);
        }

        // construir rota completa: partida -> primeiro destino -> segundo destino ...
        List<String> roteiro = new ArrayList<>();
        roteiro.add(partida);
        roteiro.addAll(pontosParaVisitar);

        double totalKm = 0;
        int numeroDoPasso = 1;
        for (int i = 0; i < roteiro.size() - 1; i++) {
            String origemNome = roteiro.get(i);
            String destinoNome = roteiro.get(i + 1);
            Vertice origem = grafo.getVerticePorNome(origemNome);
            Vertice destino = grafo.getVerticePorNome(destinoNome);

            grafo.calcularMenorCaminho(origem);
            List<Vertice> caminho = grafo.recuperarCaminho(destino);
            double distanciaSegmento = destino.getDistancia();
            totalKm += distanciaSegmento;

            System.out.printf("\nSegmento %d: %s -> %s (%.2f km)\n", i + 1, origemNome, destinoNome, distanciaSegmento);

            List<String> ruas = grafo.ruasDoCaminho(caminho);

            for (int j = 0; j < caminho.size(); j++) {
                Vertice passo = caminho.get(j);
                if (j == 0) {
                    System.out.printf("     %d. Partida em %s\n", numeroDoPasso++, passo.getNome());
                } else {
                    String rua = ruas.get(j - 1);
                    String marcador = (passo.getNome().equals(destinoNome)) ? "CHEGADA" : "chegue ao ponto";
                    System.out.printf("     %d. Pela %s, %s %s\n", numeroDoPasso++, rua, marcador, passo.getNome());
                }
            }
            System.out.printf("  Distância do segmento: %.2f km\n", distanciaSegmento);
        }

        System.out.println("\n==============================================");
        System.out.printf("Distância total do roteiro: %.2f km\n", totalKm);
        System.out.println("==============================================");
    }

    private static int lerEscolha(int min, int max) {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                int val = Integer.parseInt(linha);
                if (val < min || val > max) {
                    System.out.printf("Escolha inválida. Informe número entre %d e %d: ", min, max);
                } else {
                    return val;
                }
            } catch (NumberFormatException ex) {
                System.out.print("Entrada inválida. Digite um número: ");
            }
        }
    }
}
