import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UrnaFrame extends JFrame {

    private final List<Candidato> candidatos;
    private final List<Voto> votos = new ArrayList<>();
    private final BancoDados banco;

    private final StringBuilder numero = new StringBuilder();

    private int etapa = 0;

    private boolean votoBranco = false;
    private boolean votacaoConcluida = false;
    private boolean salvando = false;

    private Candidato candidatoEncontrado;

    private final JLabel cargoLabel = new JLabel();

    private final JPanel painelDigitos =
            new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

    private final JLabel nomeLabel = new JLabel();
    private final JLabel partidoLabel = new JLabel();
    private final JLabel mensagemLabel = new JLabel();

    public UrnaFrame(List<Candidato> candidatos, BancoDados banco) {

        this.candidatos = candidatos;
        this.banco = banco;

        setTitle("Urna Cidadã");
        setSize(1100, 700);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        montarInterface();
        atualizarTela();
    }

    private void montarInterface() {

        JPanel principal = new JPanel(new GridBagLayout());

        principal.setBackground(new Color(210, 208, 195));
        principal.setBorder(new EmptyBorder(12, 12, 12, 12));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;

        gbc.gridx = 0;
        gbc.weightx = 0.60;
        gbc.insets = new Insets(5, 5, 5, 10);

        principal.add(criarTela(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.40;
        gbc.insets = new Insets(5, 5, 5, 5);

        principal.add(criarTeclado(), gbc);

        add(principal);
    }

    private JPanel criarTela() {

        JPanel tela = new JPanel(new BorderLayout());

        tela.setBackground(new Color(245, 245, 242));

        tela.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.BLACK, 10),
                new EmptyBorder(25, 25, 25, 25)
        ));

        JPanel conteudo = new JPanel();

        conteudo.setOpaque(false);

        conteudo.setLayout(
                new BoxLayout(conteudo, BoxLayout.Y_AXIS)
        );

        JLabel titulo = new JLabel("JUSTIÇA ELEITORAL");

        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel subtitulo = new JLabel("SEU VOTO PARA");

        subtitulo.setFont(new Font("Arial", Font.BOLD, 14));

        cargoLabel.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel numeroTexto = new JLabel("Número:");

        numeroTexto.setFont(new Font("Arial", Font.PLAIN, 22));

        painelDigitos.setOpaque(false);

        JPanel linhaNumero = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );

        linhaNumero.setOpaque(false);
        linhaNumero.add(numeroTexto);
        linhaNumero.add(painelDigitos);

        nomeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        partidoLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        mensagemLabel.setFont(new Font("Arial", Font.BOLD, 20));

        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(25));

        conteudo.add(subtitulo);
        conteudo.add(Box.createVerticalStrut(5));

        conteudo.add(cargoLabel);
        conteudo.add(Box.createVerticalStrut(20));

        conteudo.add(linhaNumero);
        conteudo.add(Box.createVerticalStrut(20));

        conteudo.add(nomeLabel);
        conteudo.add(Box.createVerticalStrut(5));

        conteudo.add(partidoLabel);
        conteudo.add(Box.createVerticalStrut(15));

        conteudo.add(mensagemLabel);

        tela.add(conteudo, BorderLayout.NORTH);

        return tela;
    }

    private JPanel criarTeclado() {

        JPanel teclado = new JPanel(new GridLayout(1, 2, 10, 0));

        teclado.setOpaque(false);

        JPanel numeros = new JPanel(new GridLayout(4, 3, 8, 8));

        numeros.setOpaque(false);

        for (int i = 1; i <= 9; i++) {

            JButton botao = new JButton(String.valueOf(i));

            estilizarBotao(
                    botao,
                    new Color(60, 70, 78),
                    Color.WHITE,
                    30
            );

            botao.addActionListener(e ->
                    adicionarDigito(e.getActionCommand())
            );

            numeros.add(botao);
        }

        numeros.add(new JLabel());

        JButton zero = new JButton("0");

        estilizarBotao(
                zero,
                new Color(60, 70, 78),
                Color.WHITE,
                30
        );

        zero.addActionListener(e -> adicionarDigito("0"));

        numeros.add(zero);
        numeros.add(new JLabel());

        JPanel acoes = new JPanel(new GridLayout(3, 1, 8, 8));

        acoes.setOpaque(false);

        JButton branco = new JButton("BRANCO");
        JButton corrige = new JButton("CORRIGE");
        JButton confirma = new JButton("CONFIRMA");

        estilizarBotao(branco, Color.WHITE, Color.BLACK, 17);

        estilizarBotao(
                corrige,
                new Color(255, 165, 0),
                Color.BLACK,
                17
        );

        estilizarBotao(
                confirma,
                new Color(76, 175, 80),
                Color.WHITE,
                17
        );

        branco.addActionListener(e -> selecionarBranco());

        corrige.addActionListener(e -> corrigir());

        confirma.addActionListener(e -> confirmarNumero());

        acoes.add(branco);
        acoes.add(corrige);
        acoes.add(confirma);

        teclado.add(numeros);
        teclado.add(acoes);

        return teclado;
    }

    private void estilizarBotao(
            JButton botao,
            Color fundo,
            Color texto,
            int tamanho) {

        botao.setBackground(fundo);
        botao.setForeground(texto);
        botao.setFont(new Font("Arial", Font.BOLD, tamanho));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void adicionarDigito(String digito) {

        if (votacaoConcluida || salvando || votoBranco) {
            return;
        }

        Cargo cargo = Cargo.values()[etapa];

        if (numero.length() < cargo.getQtdDigitos()) {

            numero.append(digito);

            if (numero.length() == cargo.getQtdDigitos()) {
                buscarCandidato();
            }

            atualizarTela();
        }
    }

    private void buscarCandidato() {

        candidatoEncontrado = null;

        Cargo cargo = Cargo.values()[etapa];

        for (Candidato candidato : candidatos) {

            if (candidato.getCargo() == cargo
                    && candidato.getNumero().equals(numero.toString())) {

                candidatoEncontrado = candidato;
                break;
            }
        }
    }

    private void selecionarBranco() {

        if (votacaoConcluida || salvando) {
            return;
        }

        numero.setLength(0);

        candidatoEncontrado = null;

        votoBranco = true;

        atualizarTela();
    }

    private void corrigir() {

        if (votacaoConcluida || salvando) {
            return;
        }

        numero.setLength(0);

        candidatoEncontrado = null;

        votoBranco = false;

        atualizarTela();
    }

    private void confirmarNumero() {

        if (votacaoConcluida || salvando) {
            return;
        }

        Cargo cargo = Cargo.values()[etapa];
        String mensagem;

        if (votoBranco) {
            mensagem = "Confirma o voto em branco para "
                    + cargo.getDescricao() + "?";

        } else if (numero.length() != cargo.getQtdDigitos()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Digite os " + cargo.getQtdDigitos() + " números."
            );
            return;

        } else if (candidatoEncontrado == null) {
            mensagem = "Número não encontrado.\\n\\n"
                    + "Confirma o voto nulo?";

        } else {
            mensagem = "Candidato: " + candidatoEncontrado.getNome()
                    + "\\nPartido: " + candidatoEncontrado.getPartido().getNome()
                    + "\\nSigla: " + candidatoEncontrado.getPartido().getSigla()
                    + "\\nCargo: " + cargo.getDescricao()
                    + "\\n\\nConfirma este voto?";
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                mensagem,
                "Confirme seu voto",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            registrarVoto(cargo);
        }
    }

    private void registrarVoto(Cargo cargo) {

        TipoVoto tipo;
        String numeroVoto = numero.toString();

        if (votoBranco) {
            tipo = TipoVoto.BRANCO;
            numeroVoto = "";
        } else if (candidatoEncontrado == null) {
            tipo = TipoVoto.NULO;
        } else {
            tipo = TipoVoto.NOMINAL;
        }

        Candidato candidato = tipo == TipoVoto.NOMINAL
                ? candidatoEncontrado
                : null;

        Voto voto = new Voto(
                cargo,
                numeroVoto,
                tipo,
                candidato == null ? null : candidato.getNome(),
                candidato == null ? null : candidato.getNumero(),
                candidato == null ? null : candidato.getPartido().getNome(),
                candidato == null ? null : candidato.getPartido().getSigla()
        );

        salvando = true;
        mensagemLabel.setText("REGISTRANDO VOTO...");
        atualizarTela();

        SwingWorker<Void, Void> tarefa = new SwingWorker<>() {

            @Override
            protected Void doInBackground() throws Exception {
                banco.salvarVoto(voto);
                return null;
            }

            @Override
            protected void done() {
                salvando = false;

                try {
                    get();
                    votos.add(voto);

                    System.out.println(
                            "Voto salvo (" + banco.getClass().getSimpleName()
                                    + "): " + cargo.getDescricao()
                    );

                    avancarCargo();

                } catch (Exception e) {
                    Throwable causa = e.getCause() != null ? e.getCause() : e;

                    JOptionPane.showMessageDialog(
                            UrnaFrame.this,
                            "Não foi possível salvar o voto.\\n"
                                    + "O voto não foi avançado.\\n\\n"
                                    + causa.getMessage(),
                            "Erro ao registrar voto",
                            JOptionPane.ERROR_MESSAGE
                    );

                    causa.printStackTrace();
                    atualizarTela();
                }
            }
        };

        tarefa.execute();
    }

    private void avancarCargo() {

        etapa++;

        numero.setLength(0);

        candidatoEncontrado = null;

        votoBranco = false;

        if (etapa >= Cargo.values().length) {

            votacaoConcluida = true;

            atualizarTela();

            JOptionPane.showMessageDialog(
                    this,
                    "Votação encerrada!\nObrigado por participar."
            );

            return;
        }

        atualizarTela();
    }

    private void atualizarTela() {

        nomeLabel.setText("");
        partidoLabel.setText("");
        mensagemLabel.setText("");

        if (votacaoConcluida) {

            cargoLabel.setText("VOTAÇÃO ENCERRADA");

            atualizarDigitos("", 0);

            mensagemLabel.setText("FIM DA VOTAÇÃO");

            revalidate();
            repaint();

            return;
        }

        Cargo cargo = Cargo.values()[etapa];

        cargoLabel.setText(cargo.getDescricao().toUpperCase());

        atualizarDigitos(
                numero.toString(),
                cargo.getQtdDigitos()
        );

        if (salvando) {

            mensagemLabel.setText("REGISTRANDO VOTO...");

        } else if (votoBranco) {

            mensagemLabel.setText("VOTO EM BRANCO");

        } else if (candidatoEncontrado != null) {

            nomeLabel.setText(
                    candidatoEncontrado.getNome().toUpperCase()
            );

            partidoLabel.setText(
                    "Partido: "
                            + candidatoEncontrado.getPartido().getNome()
                            + " ("
                            + candidatoEncontrado.getPartido().getSigla()
                            + ")"
            );

        } else if (numero.length() == cargo.getQtdDigitos()) {

            mensagemLabel.setText("NÚMERO NÃO ENCONTRADO");
        }

        revalidate();
        repaint();
    }

    private void atualizarDigitos(String numero, int quantidade) {

        painelDigitos.removeAll();

        for (int i = 0; i < quantidade; i++) {

            String digito = " ";

            if (i < numero.length()) {
                digito = String.valueOf(numero.charAt(i));
            }

            JLabel campo = new JLabel(
                    digito,
                    SwingConstants.CENTER
            );

            campo.setFont(new Font("Arial", Font.BOLD, 28));

            campo.setPreferredSize(new Dimension(48, 60));

            campo.setOpaque(true);
            campo.setBackground(Color.WHITE);

            campo.setBorder(
                    new LineBorder(Color.DARK_GRAY, 1)
            );

            painelDigitos.add(campo);
        }

        painelDigitos.revalidate();
        painelDigitos.repaint();
    }

    public List<Voto> getVotos() {
        return Collections.unmodifiableList(votos);
    }
}