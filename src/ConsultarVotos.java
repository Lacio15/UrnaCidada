
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConsultarVotos {

    public static void main(String[] args) {

        String url = "jdbc:sqlite:dados/urna.db";

        String sql = """
                SELECT id, cargo, tipo_voto,
                       numero_digitado, nome_candidato,
                       nome_partido, sigla_partido
                FROM votos
                ORDER BY id
                """;

        try (Connection conexao = DriverManager.getConnection(url);
             Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery(sql)) {

            System.out.println("\n========== VOTOS REGISTRADOS ==========\n");

            int total = 0;

            while (resultado.next()) {

                System.out.println("ID: " + resultado.getInt("id"));
                System.out.println("Cargo: " + resultado.getString("cargo"));
                System.out.println("Tipo: " + resultado.getString("tipo_voto"));
                System.out.println("Número: " + resultado.getString("numero_digitado"));
                System.out.println("Candidato: " + resultado.getString("nome_candidato"));
                System.out.println("Partido: " + resultado.getString("nome_partido"));
                System.out.println("Sigla: " + resultado.getString("sigla_partido"));

                System.out.println("---------------------------------------");

                total++;
            }

            System.out.println("TOTAL DE VOTOS: " + total);

        } catch (Exception e) {
            System.out.println("Erro ao consultar banco: " + e.getMessage());
            e.printStackTrace();
        }
    }
}