/**
 * Enumeração dos cargos disponíveis na votação.
 *
 * Define os cargos em uma ordem específica, além da descrição
 * apresentada na interface e da quantidade de dígitos necessária
 * para identificar um candidato.
 *
 * A ordem dos valores também é utilizada pela interface da urna
 * para controlar a sequência de votação.
 */
public enum Cargo {

    // Cargo, descrição apresentada, quantidade de dígitos e ordem.
    PRESIDENTE("Presidente", 2, 1),
    DEPUTADO("Deputado Federal", 4, 2);

    private final String descricao;
    private final int qtdDigitos;
    private final int ordem;

    /**
     * Inicializa as informações de cada cargo.
     *
     * @param descricao nome apresentado ao usuário.
     * @param qtdDigitos quantidade de dígitos do número eleitoral.
     * @param ordem posição do cargo na sequência de votação.
     */
    Cargo(String descricao, int qtdDigitos, int ordem) {
        this.descricao = descricao;
        this.qtdDigitos = qtdDigitos;
        this.ordem = ordem;
    }

    /**
     * Retorna a descrição do cargo.
     *
     * @return nome do cargo.
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Retorna a quantidade de dígitos exigida para o cargo.
     *
     * @return quantidade de dígitos.
     */
    public int getQtdDigitos() {
        return qtdDigitos;
    }

    /**
     * Retorna a posição do cargo na sequência de votação.
     *
     * @return ordem do cargo.
     */
    public int getOrdem() {
        return ordem;
    }
}
