import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Utilitário de consulta dos votos armazenados no SQLite.
 *
 * Executa uma consulta diretamente no arquivo dados/urna.db
 * e apresenta no terminal os registros encontrados, incluindo
 * informações do cargo, tipo de voto, candidato e partido.
 *
 * Esta classe é independente da interface gráfica da urna.
 */
public class ConsultarVotos {

    /**
     * Ponto de entrada para a consulta dos votos locais.
     *
     * Abre uma conexão com o banco SQLite, executa a consulta
     * ordenada pelo ID dos registros e imprime os dados no terminal.
     * Ao final, apresenta a quantidade total de registros retornados.
     *
     * @param args argumentos recebidos na inicialização do programa.
     */
    public static void main(String[] args) {

        // Caminho do arquivo SQLite utilizado pela aplicação.
        String url = "jdbc:sqlite:dados/urna.db";

        // Consulta os campos necessários para exibir cada voto.
        String sql = """
                SELECT id, cargo, tipo_voto,
                       numero_digitado, nome_candidato,
                       nome_partido, sigla_partido
                FROM votos
                ORDER BY id
                """;

        // Os recursos JDBC são fechados automaticamente ao sair do try.
        try (Connection conexao = DriverManager.getConnection(url);
             Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery(sql)) {

            System.out.println("\n========== VOTOS REGISTRADOS ==========\n");

            int total = 0;

            // Percorre os registros retornados pela consulta.
            while (resultado.next()) {

                System.out.println("ID: " + resultado.getInt("id"));
                System.out.println("Cargo: " + resultado.getString("cargo"));
                System.out.println("Tipo: " + resultado.getString("tipo_voto"));
                System.out.println("Número: " + resultado.getString("numero_digitado"));
                System.out.println("Candidato: " + resultado.getString("nome_candidato"));
                System.out.println("Partido: " + resultado.getString("nome_partido"));
                System.out.println("Sigla: " + resultado.getString("sigla_partido"));

                System.out.println("---------------------------------------");

                // Conta cada registro apresentado.
                total++;
            }

            System.out.println("TOTAL DE VOTOS: " + total);

        } catch (Exception e) {

            // Exibe a mensagem e o rastreamento para facilitar
            // a identificação de problemas na conexão ou consulta.
            System.out.println("Erro ao consultar banco: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
