public class Candidato {

    private final String nome;
    private final String numero;
    private final Partido partido;
    private final Cargo cargo;

    public Candidato(String nome, String numero, Partido partido, Cargo cargo) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do candidato é obrigatório.");
        }
        if (numero == null || !numero.matches("\\d+")) {
            throw new IllegalArgumentException("O número do candidato deve conter apenas dígitos.");
        }
        if (partido == null) {
            throw new IllegalArgumentException("O partido do candidato é obrigatório.");
        }
        if (cargo == null) {
            throw new IllegalArgumentException("O cargo do candidato é obrigatório.");
        }
        if (numero.length() != cargo.getQtdDigitos()) {
            throw new IllegalArgumentException(
                    "O número do candidato deve possuir " + cargo.getQtdDigitos() + " dígitos."
            );
        }

        this.nome = nome.trim();
        this.numero = numero;
        this.partido = partido;
        this.cargo = cargo;
    }

    public String getNome() {
        return nome;
    }

    public String getNumero() {
        return numero;
    }

    public Partido getPartido() {
        return partido;
    }

    public Cargo getCargo() {
        return cargo;
    }
}
