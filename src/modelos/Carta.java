package modelos;

public class Carta {
    private int id;
    private boolean sorte; // true sorte false azar
    private String descricao;
    private Carta proximaCarta;

    public Carta(int id, boolean sorte, String descricao) {
        this.id = id;
        this.sorte = sorte;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public boolean isSorte() {
        return sorte;
    }

    public String getDescricao() {
        return descricao;
    }

    public Carta getProximaCarta() {
        return proximaCarta;
    }

    public void setProximaCarta(Carta proximaCarta) {
        this.proximaCarta = proximaCarta;
    }
}
