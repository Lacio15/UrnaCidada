public class Voto {
    private Cargo cargo;
    private String numeroDigitado;
    private TipoVoto tipoVoto;

    public Voto(Cargo cargo, String numeroDigitado, TipoVoto tipoVoto) {
        this.cargo = cargo;
        this.numeroDigitado = numeroDigitado;
        this.tipoVoto = tipoVoto;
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
}
