/**
 * Representa um candidato disponível para votação.
 *
 * Armazena o nome, número eleitoral, partido e cargo do candidato.
 * Os atributos são imutáveis após a criação do objeto.
 *
 * A classe também valida os dados recebidos pelo construtor,
 * impedindo o cadastro de candidatos com informações inválidas.
 */
public class Candidato {

    // Dados de identificação do candidato.
    private final String nome;
    private final String numero;

    // Partido e cargo aos quais o candidato está associado.
    private final Partido partido;
    private final Cargo cargo;

    /**
     * Cria um candidato com seus dados eleitorais.
     *
     * Verifica se os campos obrigatórios foram preenchidos e se
     * o número eleitoral contém apenas dígitos e possui a
     * quantidade exigida pelo cargo escolhido.
     *
     * @param nome nome completo do candidato.
     * @param numero número eleitoral do candidato.
     * @param partido partido ao qual o candidato pertence.
     * @param cargo cargo para o qual o candidato concorre.
     *
     * @throws IllegalArgumentException caso algum dado seja inválido.
     */
    public Candidato(String nome, String numero, Partido partido, Cargo cargo) {

        // Verifica se o nome foi informado.
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do candidato é obrigatório.");
        }

        // Verifica se o número existe e contém somente dígitos.
        if (numero == null || !numero.matches("\\d+")) {
            throw new IllegalArgumentException("O número do candidato deve conter apenas dígitos.");
        }

        // Verifica se o candidato possui um partido associado.
        if (partido == null) {
            throw new IllegalArgumentException("O partido do candidato é obrigatório.");
        }

        // Verifica se o cargo foi informado.
        if (cargo == null) {
            throw new IllegalArgumentException("O cargo do candidato é obrigatório.");
        }

        // Garante que o número tenha a quantidade de dígitos
        // definida para o cargo correspondente.
        if (numero.length() != cargo.getQtdDigitos()) {
            throw new IllegalArgumentException(
                    "O número do candidato deve possuir " + cargo.getQtdDigitos() + " dígitos."
            );
        }

        // Inicializa os atributos após a validação dos dados.
        this.nome = nome.trim();
        this.numero = numero;
        this.partido = partido;
        this.cargo = cargo;
    }

    /**
     * Retorna o nome do candidato.
     *
     * @return nome do candidato.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o número eleitoral do candidato.
     *
     * @return número eleitoral.
     */
    public String getNumero() {
        return numero;
    }

    /**
     * Retorna o partido associado ao candidato.
     *
     * @return objeto Partido do candidato.
     */
    public Partido getPartido() {
        return partido;
    }

    /**
     * Retorna o cargo para o qual o candidato concorre.
     *
     * @return cargo do candidato.
     */
    public Cargo getCargo() {
        return cargo;
    }
}
