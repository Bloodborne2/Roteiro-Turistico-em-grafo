import java.util.ArrayList;
import java.util.List;

public class Vertice implements Comparable<Vertice> {
    private String nome;
    private List<Aresta> adjacencias;
    private double distancia;
    private Vertice anterior;

    public Vertice(String nome) {
        this.nome = nome;
        this.adjacencias = new ArrayList<>();
        this.distancia = Double.POSITIVE_INFINITY;
        this.anterior = null;
    }

    public String getNome() {
        return nome;
    }

    public List<Aresta> getAdjacencias() {
        return adjacencias;
    }

    public void addAresta(Vertice v, double peso, String nomeDaRua) {
        adjacencias.add(new Aresta(v, peso, nomeDaRua));
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public Vertice getAnterior() {
        return anterior;
    }

    public void setAnterior(Vertice anterior) {
        this.anterior = anterior;
    }

    public void reset() {
        this.distancia = Double.POSITIVE_INFINITY;
        this.anterior = null;
    }

    @Override
    public int compareTo(Vertice o) {
        return Double.compare(this.distancia, o.distancia);
    }

    @Override
    public String toString() {
        return nome;
    }
}
