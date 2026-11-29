/**
 * Enumeração dos tipos de voto aceitos pela urna.
 *
 * NOMINAL representa um voto direcionado a um candidato válido.
 * BRANCO representa a opção de votar em branco.
 * NULO representa um número digitado que não corresponde
 * a nenhum candidato cadastrado.
 */
public enum TipoVoto {

    // Voto direcionado a um candidato cadastrado.
    NOMINAL,

    // Voto em branco, sem indicação de candidato.
    BRANCO,

    // Voto inválido por número não encontrado.
    NULO
}
