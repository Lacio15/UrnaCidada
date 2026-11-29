import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.List;

/**
 * Classe responsável por iniciar a aplicação Urna Cidadã.
 *
 * Apresenta ao usuário a opção de utilizar o armazenamento local
 * SQLite ou o banco de dados em nuvem Firebase Firestore.
 *
 * Após estabelecer a conexão com o banco escolhido, cria os partidos
 * e candidatos utilizados na simulação e inicia a interface gráfica.
 */
public class Main {

    /**
     * Método principal da aplicação.
     *
     * Apresenta a seleção do banco de dados, inicializa a conexão
     * escolhida e prepara os dados dos candidatos.
     *
     * A interface gráfica é iniciada pela Event Dispatch Thread (EDT),
     * garantindo o funcionamento correto dos componentes Swing.
     *
     * @param args argumentos recebidos na inicialização do programa.
     */
    public static void main(String[] args) {

        // Opções de armazenamento disponíveis para o usuário.
        String[] opcoes = {
                "Local (SQLite)",
                "Firebase (Firestore)"
        };

        // Exibe a janela para selecionar o banco de dados.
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

        // Encerra a inicialização caso o usuário feche a janela.
        if (escolha == JOptionPane.CLOSED_OPTION) {
            return;
        }

        // Utiliza a interface BancoDados para permitir a troca
        // entre diferentes implementações de armazenamento.
        BancoDados banco;

        try {

            // Inicializa a implementação correspondente à escolha.
            if (escolha == 0) {
                banco = new BancoLocal();
                System.out.println("Banco local SQLite conectado.");
            } else {
                banco = new BancoFirebase();
                System.out.println("Firebase conectado com sucesso!");
            }

        } catch (Exception e) {

            // Informa ao usuário que não foi possível conectar
            // ao banco de dados selecionado.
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

        // Cadastro dos partidos utilizados na simulação.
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

        // Lista imutável com os candidatos disponíveis para votação.
        // Cada candidato está associado a um partido e a um cargo.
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

        // Inicia a interface gráfica na thread responsável
        // pelo processamento dos componentes Swing.
        SwingUtilities.invokeLater(() -> {
            UrnaFrame urna = new UrnaFrame(candidatos, banco);
            urna.setVisible(true);
        });
    }
}
