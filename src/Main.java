import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        String[] opcoes = {
                "Local (SQLite)",
                "Firebase (Firestore)"
        };

        int escolha = JOptionPane.showOptionDialog(
                null,
                "Escolha onde os votos serão armazenados:",
                "Urna Cidadã - Modo de execução",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        if (escolha == JOptionPane.CLOSED_OPTION) {
            return;
        }

        BancoDados banco;

        try {
            if (escolha == 0) {
                banco = new BancoLocal();
                System.out.println("Banco local SQLite conectado.");
            } else {
                banco = new BancoFirebase();
                System.out.println("Firebase conectado com sucesso!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Não foi possível iniciar o armazenamento escolhido.\n\n"
                            + e.getMessage()
                            + (escolha == 1
                            ? "\n\nVerifique a variável GOOGLE_APPLICATION_CREDENTIALS."
                            : ""),
                    "Erro de conexão",
                    JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
            return;
        }

        Partido pma = new Partido(
                "Partido do Meio Ambiente",
                "PMA",
                "13"
        );

        Partido pci = new Partido(
                "Partido da Ciência e da Inovação",
                "PCI",
                "27"
        );

        Partido pce = new Partido(
                "Partido da Cultura e da Educação",
                "PCE",
                "38"
        );

        Partido pct = new Partido(
                "Partido da Comunidade e do Trabalho",
                "PCT",
                "49"
        );

        List<Candidato> candidatos = List.of(
                new Candidato("Lara Monteiro", "13", pma, Cargo.PRESIDENTE),
                new Candidato("Bruno Azevedo", "1301", pma, Cargo.DEPUTADO),
                new Candidato("Camila Nunes", "1302", pma, Cargo.DEPUTADO),

                new Candidato("Rafael Dantas", "27", pci, Cargo.PRESIDENTE),
                new Candidato("Helena Prado", "2701", pci, Cargo.DEPUTADO),
                new Candidato("Caio Tavares", "2702", pci, Cargo.DEPUTADO),

                new Candidato("Marina Valença", "38", pce, Cargo.PRESIDENTE),
                new Candidato("Diego Farias", "3801", pce, Cargo.DEPUTADO),
                new Candidato("Beatriz Lemos", "3802", pce, Cargo.DEPUTADO),

                new Candidato("André Vasconcelos", "49", pct, Cargo.PRESIDENTE),
                new Candidato("Júlia Barreto", "4901", pct, Cargo.DEPUTADO),
                new Candidato("Mateus Rocha", "4902", pct, Cargo.DEPUTADO)
        );

        SwingUtilities.invokeLater(() -> {
            UrnaFrame urna = new UrnaFrame(candidatos, banco);
            urna.setVisible(true);
        });
    }
}