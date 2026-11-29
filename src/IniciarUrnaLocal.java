import java.util.List;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

/**
 * Ponto de entrada da execução local da Urna Cidadã.
 *
 * Inicializa o banco SQLite, cadastra os partidos e candidatos
 * utilizados na simulação e abre a interface de votação.
 *
 * Para executar a versão conectada ao Firebase, utilize a classe
 * Main como ponto de entrada.
 */
public class IniciarUrnaLocal {

    /**
     * Inicializa a aplicação utilizando o banco de dados SQLite.
     *
     * Primeiro estabelece a conexão com o banco local. Caso ocorra
     * uma falha, apresenta uma mensagem e encerra a execução.
     * Em seguida, cria os dados da simulação e inicia a interface
     * gráfica na Event Dispatch Thread do Swing.
     *
     * @param args argumentos recebidos na inicialização do programa.
     */
    public static void main(String[] args) {

        // Referência à interface comum de armazenamento.
        BancoDados banco;

        try {
            // Inicializa a implementação SQLite do armazenamento.
            banco = new BancoLocal();
            System.out.println("Banco local SQLite conectado.");

        } catch (Exception e) {

            // Informa ao usuário que não foi possível abrir o banco local.
            JOptionPane.showMessageDialog(
                    null,
                    "Não foi possível iniciar o banco local.\n\n"
                            + e.getMessage(),
                    "Erro de conexão",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
            return;
        }

        // Criação dos partidos utilizados na simulação.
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

        // Cadastro dos candidatos e associação com seus partidos e cargos.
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

        // Cria e exibe a janela na thread apropriada para componentes Swing.
        SwingUtilities.invokeLater(() -> {
            UrnaFrame urna = new UrnaFrame(candidatos, banco);
            urna.setVisible(true);
        });
    }
}
