/**
 * Representa um partido político cadastrado na aplicação.
 *
 * Armazena o nome, a sigla e o número eleitoral do partido.
 * Seus atributos são imutáveis após a criação do objeto.
 *
 * O construtor realiza validações para garantir que os dados
 * obrigatórios estejam preenchidos e que o número possua
 * exatamente dois dígitos.
 */
public class Partido {

    // Identificação do partido.
    private final String nome;
    private final String sigla;
    private final String numero;

    /**
     * Cria um partido com seus dados de identificação.
     *
     * @param nome nome completo do partido.
     * @param sigla sigla utilizada para identificar o partido.
     * @param numero número eleitoral do partido.
     *
     * @throws IllegalArgumentException caso algum dado seja inválido.
     */
    public Partido(String nome, String sigla, String numero) {

        // Verifica se o nome foi informado.
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do partido é obrigatório.");
        }

        // Verifica se a sigla foi informada.
        if (sigla == null || sigla.isBlank()) {
            throw new IllegalArgumentException("A sigla do partido é obrigatória.");
        }

        // Garante que o número do partido tenha exatamente dois dígitos.
        if (numero == null || !numero.matches("\\d{2}")) {
            throw new IllegalArgumentException("O número do partido deve conter exatamente 2 dígitos.");
        }

        // Armazena os dados, removendo espaços desnecessários.
        // A sigla é padronizada em letras maiúsculas.
        this.nome = nome.trim();
        this.sigla = sigla.trim().toUpperCase();
        this.numero = numero;
    }

    /**
     * Retorna o nome completo do partido.
     *
     * @return nome do partido.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a sigla do partido.
     *
     * @return sigla em letras maiúsculas.
     */
    public String getSigla() {
        return sigla;
    }

    /**
     * Retorna o número eleitoral do partido.
     *
     * @return número do partido.
     */
    public String getNumero() {
        return numero;
    }
}
