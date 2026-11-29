public enum Cargo {

    PRESIDENTE("Presidente", 2, 1),
    DEPUTADO("Deputado Federal", 4, 2);

    private final String descricao;
    private final int qtdDigitos;
    private final int ordem;

    Cargo(String descricao, int qtdDigitos, int ordem) {
        this.descricao = descricao;
        this.qtdDigitos = qtdDigitos;
        this.ordem = ordem;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getQtdDigitos() {
        return qtdDigitos;
    }

    public int getOrdem() {
        return ordem;
    }
}