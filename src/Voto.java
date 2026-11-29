public class Voto {

    private final Cargo cargo;
    private final String numeroDigitado;
    private final TipoVoto tipoVoto;
    private final String nomeCandidato;
    private final String numeroCandidato;
    private final String nomePartido;
    private final String siglaPartido;

    public Voto(Cargo cargo, String numeroDigitado, TipoVoto tipoVoto) {
        this(cargo, numeroDigitado, tipoVoto, null, null, null, null);
    }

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

    public Cargo getCargo() {
        return cargo;
    }

    public String getNumeroDigitado() {
        return numeroDigitado;
    }

    public TipoVoto getTipoVoto() {
        return tipoVoto;
    }

    public String getNomeCandidato() {
        return nomeCandidato;
    }

    public String getNumeroCandidato() {
        return numeroCandidato;
    }

    public String getNomePartido() {
        return nomePartido;
    }

    public String getSiglaPartido() {
        return siglaPartido;
    }
}