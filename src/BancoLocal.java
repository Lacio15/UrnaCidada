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
 * Persistência local utilizando SQLite.
 * O arquivo do banco é criado automaticamente em dados/urna.db.
 */
public class BancoLocal implements BancoDados {

    private final Connection conexao;

    public BancoLocal() throws Exception {
        Path pastaDados = Path.of("dados");
        Files.createDirectories(pastaDados);

        String url = "jdbc:sqlite:" + pastaDados.resolve("urna.db");
        conexao = DriverManager.getConnection(url);

        criarTabela();
    }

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

        try (Statement comando = conexao.createStatement()) {
            comando.execute(sql);
        }
    }

    @Override
    public void salvarVoto(Voto voto) throws Exception {
        String sql = """
                INSERT INTO votos (
                    cargo, cargo_codigo, numero_digitado, tipo_voto,
                    nome_candidato, numero_candidato, nome_partido, sigla_partido
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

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

    @Override
    public List<Voto> listarVotos() throws Exception {
        List<Voto> votos = new ArrayList<>();
        String sql = """
                SELECT cargo_codigo, numero_digitado, tipo_voto,
                       nome_candidato, numero_candidato, nome_partido, sigla_partido
                FROM votos ORDER BY id
                """;

        try (Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery(sql)) {

            while (resultado.next()) {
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

    @Override
    public void close() throws Exception {
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
    }
}