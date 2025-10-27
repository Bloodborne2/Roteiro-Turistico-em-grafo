import java.util.*;

public class Grafo {
    private List<Vertice> vertices;

    public Grafo() {
        this.vertices = new ArrayList<>();
    }

    public void adicionarVertice(Vertice v) {
        vertices.add(v);
    }

    public Vertice getVerticePorNome(String nome) {
        for (Vertice v : vertices) {
            if (v.getNome().equalsIgnoreCase(nome)) return v;
        }
        return null;
    }

    public List<Vertice> getVertices() {
        return vertices;
    }

    // Dijkstra sem cache: recalcula sempre
    public void calcularMenorCaminho(Vertice origem) {
        // reset
        for (Vertice v : vertices) v.reset();

        origem.setDistancia(0);
        PriorityQueue<Vertice> pq = new PriorityQueue<>();
        pq.add(origem);

        while (!pq.isEmpty()) {
            Vertice atual = pq.poll();

            for (Aresta aresta : atual.getAdjacencias()) {
                Vertice vizinho = aresta.getDestino();
                double novoPeso = atual.getDistancia() + aresta.getPeso();
                if (novoPeso < vizinho.getDistancia()) {
                    vizinho.setDistancia(novoPeso);
                    vizinho.setAnterior(atual);
                    // atualizar fila (simples re-add)
                    pq.remove(vizinho);
                    pq.add(vizinho);
                }
            }
        }
    }

    public List<Vertice> recuperarCaminho(Vertice destino) {
        List<Vertice> caminho = new ArrayList<>();
        Vertice v = destino;
        while (v != null) {
            caminho.add(0, v);
            v = v.getAnterior();
        }
        return caminho;
    }

    public double distanciaEntre(Vertice a, Vertice b) {
        calcularMenorCaminho(a);
        return b.getDistancia();
    }

    // encontra também as arestas/ruas entre os vértices do caminho (para impressão)
    public List<String> ruasDoCaminho(List<Vertice> caminho) {
        List<String> ruas = new ArrayList<>();
        for (int i = 0; i < caminho.size() - 1; i++) {
            Vertice atual = caminho.get(i);
            Vertice prox = caminho.get(i + 1);
            String nomeRua = "rua desconhecida";
            for (Aresta ar : atual.getAdjacencias()) {
                if (ar.getDestino() == prox) {
                    nomeRua = ar.getNomeDaRua();
                    break;
                }
            }
            ruas.add(nomeRua);
        }
        return ruas;
    }
}
