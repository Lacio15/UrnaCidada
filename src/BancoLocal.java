import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementa o armazenamento local dos votos utilizando SQLite.
 *
 * Cria o diretório de dados e o arquivo do banco quando necessário.
 * Implementa as operações definidas pela interface BancoDados,
 * permitindo salvar, consultar e encerrar a conexão com o banco.
 */
public class BancoLocal implements BancoDados {

    // Conexão mantida durante o uso do armazenamento local.
    private final Connection conexao;

    /**
     * Inicializa o banco de dados local.
     *
     * Cria o diretório "dados" caso ele ainda não exista,
     * estabelece a conexão com o arquivo urna.db e garante
     * que a tabela necessária esteja criada.
     *
     * @throws Exception caso ocorra uma falha na criação do diretório,
     *                   na conexão ou na criação da tabela.
     */
    public BancoLocal() throws Exception {

        // Define e cria o diretório utilizado para armazenar o banco.
        Path pastaDados = Path.of("dados");
        Files.createDirectories(pastaDados);

        // Monta o endereço JDBC do arquivo SQLite.
        String url = "jdbc:sqlite:" + pastaDados.resolve("urna.db");
        conexao = DriverManager.getConnection(url);

        criarTabela();
    }

    /**
     * Cria a tabela de votos caso ela ainda não exista.
     *
     * A tabela armazena os dados do cargo, número digitado,
     * tipo de voto, informações do candidato e do partido,
     * além da data e hora geradas pelo próprio SQLite.
     *
     * O comando IF NOT EXISTS evita recriar uma tabela existente.
     *
     * @throws Exception caso o comando SQL não possa ser executado.
     */
    private void criarTabela() throws Exception {
        String sql = """
                CREATE TABLE IF NOT EXISTS votos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    cargo TEXT NOT NULL,
                    cargo_codigo TEXT NOT NULL,
                    numero_digitado TEXT NOT NULL,
                    tipo_voto TEXT NOT NULL,
                    nome_candidato TEXT,
                    numero_candidato TEXT,
                    nome_partido TEXT,
                    sigla_partido TEXT,
                    data_hora TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP
                )
                """;

        // O Statement é fechado automaticamente ao final do bloco.
        try (Statement comando = conexao.createStatement()) {
            comando.execute(sql);
        }
    }

    /**
     * Insere um voto na tabela votos.
     *
     * Utiliza PreparedStatement para associar os valores aos
     * parâmetros da instrução SQL. Os dados opcionais de candidato
     * e partido podem ser nulos em votos brancos ou nulos.
     *
     * @param voto objeto com as informações que serão armazenadas.
     * @throws Exception caso ocorra uma falha durante a inserção.
     */
    @Override
    public void salvarVoto(Voto voto) throws Exception {
        String sql = """
                INSERT INTO votos (
                    cargo, cargo_codigo, numero_digitado, tipo_voto,
                    nome_candidato, numero_candidato, nome_partido, sigla_partido
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        // Prepara a instrução e associa cada campo ao parâmetro correspondente.
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, voto.getCargo().getDescricao());
            comando.setString(2, voto.getCargo().name());
            comando.setString(3, voto.getNumeroDigitado());
            comando.setString(4, voto.getTipoVoto().name());
            comando.setString(5, voto.getNomeCandidato());
            comando.setString(6, voto.getNumeroCandidato());
            comando.setString(7, voto.getNomePartido());
            comando.setString(8, voto.getSiglaPartido());

            comando.executeUpdate();
        }
    }

    /**
     * Consulta os votos armazenados no banco local.
     *
     * Recupera os registros em ordem crescente de ID e reconstrói
     * cada linha como um objeto Voto. Os códigos armazenados são
     * convertidos novamente para os enums Cargo e TipoVoto.
     *
     * @return lista de votos encontrados na tabela.
     * @throws Exception caso ocorra uma falha durante a consulta
     *                   ou a conversão dos dados.
     */
    @Override
    public List<Voto> listarVotos() throws Exception {
        List<Voto> votos = new ArrayList<>();

        String sql = """
                SELECT cargo_codigo, numero_digitado, tipo_voto,
                       nome_candidato, numero_candidato, nome_partido, sigla_partido
                FROM votos ORDER BY id
                """;

        // Fecha automaticamente o Statement e o ResultSet após a consulta.
        try (Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery(sql)) {

            while (resultado.next()) {

                // Converte cada registro retornado em um objeto Voto.
                votos.add(new Voto(
                        Cargo.valueOf(resultado.getString("cargo_codigo")),
                        resultado.getString("numero_digitado"),
                        TipoVoto.valueOf(resultado.getString("tipo_voto")),
                        resultado.getString("nome_candidato"),
                        resultado.getString("numero_candidato"),
                        resultado.getString("nome_partido"),
                        resultado.getString("sigla_partido")
                ));
            }
        }

        return votos;
    }

    /**
     * Encerra a conexão com o banco SQLite.
     *
     * Verifica se a conexão existe e ainda está aberta antes
     * de fechá-la, evitando tentar encerrar uma conexão já fechada.
     *
     * @throws Exception caso ocorra uma falha ao fechar a conexão.
     */
    @Override
    public void close() throws Exception {
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
    }
}
