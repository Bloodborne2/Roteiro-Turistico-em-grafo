public class Aresta {
    private Vertice destino;
    private double peso; // Distância em km
    private String nomeDaRua; // NOVO: Nome da rua ou ladeira

    public Aresta(Vertice destino, double peso, String nomeDaRua) {
        this.destino = destino;
        this.peso = peso;
        this.nomeDaRua = nomeDaRua;
    }

    // --- Getters ---
    public Vertice getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }
    
    // NOVO GETTER
    public String getNomeDaRua() {
        return nomeDaRua;
    }
}