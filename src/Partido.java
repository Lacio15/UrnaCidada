public class Partido {

    private final String nome;
    private final String sigla;
    private final String numero;

    public Partido(String nome, String sigla, String numero) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do partido é obrigatório.");
        }
        if (sigla == null || sigla.isBlank()) {
            throw new IllegalArgumentException("A sigla do partido é obrigatória.");
        }
        if (numero == null || !numero.matches("\\d{2}")) {
            throw new IllegalArgumentException("O número do partido deve conter exatamente 2 dígitos.");
        }

        this.nome = nome.trim();
        this.sigla = sigla.trim().toUpperCase();
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public String getSigla() {
        return sigla;
    }

    public String getNumero() {
        return numero;
    }
}
