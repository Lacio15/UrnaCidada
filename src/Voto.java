/**
 * Representa um voto registrado durante a votação.
 *
 * Armazena o cargo escolhido, o número digitado, o tipo de voto
 * e, quando aplicável, os dados do candidato e do partido.
 *
 * Os campos relacionados ao candidato e ao partido podem ser nulos
 * quando o voto for branco ou nulo.
 *
 * A classe é utilizada pelas implementações de armazenamento
 * SQLite e Firebase para persistir e recuperar os votos.
 */
public class Voto {

    // Cargo para o qual o voto foi realizado.
    private final Cargo cargo;

    // Número digitado pelo eleitor na urna.
    private final String numeroDigitado;

    // Classificação do voto: nominal, branco ou nulo.
    private final TipoVoto tipoVoto;

    // Dados do candidato e do partido, quando houver voto nominal.
    private final String nomeCandidato;
    private final String numeroCandidato;
    private final String nomePartido;
    private final String siglaPartido;

    /**
     * Cria um voto contendo apenas as informações básicas.
     *
     * Este construtor delega a inicialização ao construtor completo,
     * preenchendo os dados de candidato e partido com null.
     *
     * @param cargo cargo ao qual o voto pertence.
     * @param numeroDigitado número informado na urna.
     * @param tipoVoto classificação do voto.
     */
    public Voto(Cargo cargo, String numeroDigitado, TipoVoto tipoVoto) {
        this(cargo, numeroDigitado, tipoVoto, null, null, null, null);
    }

    /**
     * Cria um voto com todos os seus dados.
     *
     * Permite registrar as informações do candidato e do partido
     * quando o voto for nominal. Para votos brancos ou nulos,
     * esses dados podem ser informados como null.
     *
     * @param cargo cargo ao qual o voto pertence.
     * @param numeroDigitado número digitado pelo eleitor.
     * @param tipoVoto classificação do voto.
     * @param nomeCandidato nome do candidato, quando aplicável.
     * @param numeroCandidato número eleitoral do candidato.
     * @param nomePartido nome do partido do candidato.
     * @param siglaPartido sigla do partido do candidato.
     */
    public Voto(
            Cargo cargo,
            String numeroDigitado,
            TipoVoto tipoVoto,
            String nomeCandidato,
            String numeroCandidato,
            String nomePartido,
            String siglaPartido
    ) {
        this.cargo = cargo;
        this.numeroDigitado = numeroDigitado;
        this.tipoVoto = tipoVoto;
        this.nomeCandidato = nomeCandidato;
        this.numeroCandidato = numeroCandidato;
        this.nomePartido = nomePartido;
        this.siglaPartido = siglaPartido;
    }

    /**
     * Retorna o cargo ao qual o voto pertence.
     *
     * @return cargo do voto.
     */
    public Cargo getCargo() {
        return cargo;
    }

    /**
     * Retorna o número digitado pelo eleitor.
     *
     * @return número informado na votação.
     */
    public String getNumeroDigitado() {
        return numeroDigitado;
    }

    /**
     * Retorna a classificação do voto.
     *
     * @return tipo do voto.
     */
    public TipoVoto getTipoVoto() {
        return tipoVoto;
    }

    /**
     * Retorna o nome do candidato, quando houver.
     *
     * @return nome do candidato ou null.
     */
    public String getNomeCandidato() {
        return nomeCandidato;
    }

    /**
     * Retorna o número eleitoral do candidato, quando houver.
     *
     * @return número do candidato ou null.
     */
    public String getNumeroCandidato() {
        return numeroCandidato;
    }

    /**
     * Retorna o nome do partido associado ao voto.
     *
     * @return nome do partido ou null.
     */
    public String getNomePartido() {
        return nomePartido;
    }

    /**
     * Retorna a sigla do partido associado ao voto.
     *
     * @return sigla do partido ou null.
     */
    public String getSiglaPartido() {
        return siglaPartido;
    }
}
