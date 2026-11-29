import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Janela principal da Urna Cidadã.
 *
 * Controla a interface gráfica e o fluxo de votação dos cargos
 * cadastrados no enum Cargo. Recebe a lista de candidatos e uma
 * implementação de BancoDados, sem depender de um banco específico.
 *
 * A classe também mantém os votos registrados durante a execução
 * e realiza a gravação em segundo plano para não bloquear a interface.
 */
public class UrnaFrame extends JFrame {

    // Dados utilizados durante a votação.
    private final List<Candidato> candidatos;
    private final List<Voto> votos = new ArrayList<>();
    private final BancoDados banco;

    // Armazena os dígitos informados pelo eleitor.
    private final StringBuilder numero = new StringBuilder();

    // Índice do cargo atual na sequência definida por Cargo.values().
    private int etapa = 0;

    // Estados que controlam as ações permitidas na urna.
    private boolean votoBranco = false;
    private boolean votacaoConcluida = false;
    private boolean salvando = false;

    // Candidato correspondente ao número digitado, quando encontrado.
    private Candidato candidatoEncontrado;

    // Componentes da interface que são atualizados durante a votação.
    private final JLabel cargoLabel = new JLabel();

    private final JPanel painelDigitos =
            new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

    private final JLabel nomeLabel = new JLabel();
    private final JLabel partidoLabel = new JLabel();
    private final JLabel mensagemLabel = new JLabel();

    /**
     * Cria a janela da urna e prepara a votação.
     *
     * Recebe os candidatos disponíveis e o banco responsável por
     * armazenar os votos. Configura as propriedades da janela,
     * monta os componentes visuais e apresenta a primeira etapa.
     *
     * @param candidatos lista de candidatos disponíveis.
     * @param banco implementação de armazenamento dos votos.
     */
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

    /**
     * Organiza os painéis principais da janela.
     *
     * Utiliza GridBagLayout para dividir a área entre a tela
     * de identificação do voto e o teclado de interação.
     */
    private void montarInterface() {

        JPanel principal = new JPanel(new GridBagLayout());

        principal.setBackground(new Color(210, 208, 195));
        principal.setBorder(new EmptyBorder(12, 12, 12, 12));

        GridBagConstraints gbc = new GridBagConstraints();

        // Configura o preenchimento vertical dos componentes.
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;

        // A tela ocupa 60% da largura disponível.
        gbc.gridx = 0;
        gbc.weightx = 0.60;
        gbc.insets = new Insets(5, 5, 5, 10);

        principal.add(criarTela(), gbc);

        // O teclado ocupa os 40% restantes.
        gbc.gridx = 1;
        gbc.weightx = 0.40;
        gbc.insets = new Insets(5, 5, 5, 5);

        principal.add(criarTeclado(), gbc);

        add(principal);
    }

    /**
     * Cria a área visual que apresenta as informações da votação.
     *
     * Inclui o cargo atual, os espaços destinados aos números,
     * os dados do candidato encontrado e as mensagens de estado.
     *
     * @return painel que representa a tela da urna.
     */
    private JPanel criarTela() {

        JPanel tela = new JPanel(new BorderLayout());

        tela.setBackground(new Color(245, 245, 242));

        tela.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.BLACK, 10),
                new EmptyBorder(25, 25, 25, 25)
        ));

        JPanel conteudo = new JPanel();

        conteudo.setOpaque(false);

        // Organiza os elementos verticalmente.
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

        // Agrupa o texto "Número" e os campos de dígitos.
        JPanel linhaNumero = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );

        linhaNumero.setOpaque(false);
        linhaNumero.add(numeroTexto);
        linhaNumero.add(painelDigitos);

        nomeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        partidoLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        mensagemLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Adiciona os elementos na ordem em que aparecem na tela.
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

    /**
     * Cria o teclado numérico e os botões de ação.
     *
     * Os botões numéricos chamam adicionarDigito(). Os botões
     * BRANCO, CORRIGE e CONFIRMA executam as ações correspondentes
     * ao fluxo de votação.
     *
     * @return painel que contém os controles da urna.
     */
    private JPanel criarTeclado() {

        JPanel teclado = new JPanel(new GridLayout(1, 2, 10, 0));

        teclado.setOpaque(false);

        JPanel numeros = new JPanel(new GridLayout(4, 3, 8, 8));

        numeros.setOpaque(false);

        // Cria os botões de 1 a 9 e associa cada um à entrada de dígito.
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

        // Espaço vazio para posicionar o botão zero na linha inferior.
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

        // Painel com as três ações disponíveis ao eleitor.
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

    /**
     * Aplica a formatação visual padrão a um botão.
     *
     * Centraliza a configuração de cores, fonte, borda e cursor,
     * evitando repetir essas propriedades em cada botão criado.
     *
     * @param botao componente que será estilizado.
     * @param fundo cor de fundo do botão.
     * @param texto cor do texto.
     * @param tamanho tamanho da fonte.
     */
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

    /**
     * Adiciona um dígito ao número que está sendo informado.
     *
     * Bloqueia a entrada quando a votação terminou, quando um voto
     * está sendo salvo ou quando o voto em branco foi selecionado.
     * Também respeita a quantidade de dígitos exigida pelo cargo.
     *
     * Ao completar o número, procura um candidato correspondente
     * e atualiza as informações exibidas na tela.
     *
     * @param digito dígito recebido do botão pressionado.
     */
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

    /**
     * Procura um candidato pelo número digitado e pelo cargo atual.
     *
     * A busca considera os dois critérios para evitar que um número
     * de outro cargo seja reconhecido como candidato válido.
     * Se não houver correspondência, candidatoEncontrado permanece null.
     */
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

    /**
     * Seleciona a opção de voto em branco.
     *
     * Limpa o número digitado e remove qualquer candidato encontrado.
     * A ação é ignorada se a votação já terminou ou se existe
     * uma operação de salvamento em andamento.
     */
    private void selecionarBranco() {

        if (votacaoConcluida || salvando) {
            return;
        }

        numero.setLength(0);

        candidatoEncontrado = null;

        votoBranco = true;

        atualizarTela();
    }

    /**
     * Limpa a entrada atual para permitir uma nova digitação.
     *
     * Também desfaz a seleção de voto em branco e remove
     * o candidato anteriormente encontrado.
     */
    private void corrigir() {

        if (votacaoConcluida || salvando) {
            return;
        }

        numero.setLength(0);

        candidatoEncontrado = null;

        votoBranco = false;

        atualizarTela();
    }

    /**
     * Valida a entrada e solicita a confirmação do eleitor.
     *
     * Verifica se foi selecionado voto em branco, se o número possui
     * a quantidade correta de dígitos e se corresponde a um candidato.
     * Quando o número não é encontrado, apresenta a possibilidade
     * de confirmar um voto nulo.
     *
     * O registro só é iniciado após a confirmação do usuário.
     */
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
            mensagem = "Número não encontrado.\n\n"
                    + "Confirma o voto nulo?";

        } else {
            mensagem = "Candidato: " + candidatoEncontrado.getNome()
                    + "\nPartido: " + candidatoEncontrado.getPartido().getNome()
                    + "\nSigla: " + candidatoEncontrado.getPartido().getSigla()
                    + "\nCargo: " + cargo.getDescricao()
                    + "\n\nConfirma este voto?";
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

    /**
     * Monta o objeto Voto e inicia sua gravação no banco de dados.
     *
     * Determina se o voto é nominal, branco ou nulo e inclui os dados
     * do candidato e do partido somente quando aplicável.
     *
     * O salvamento é executado em um SwingWorker para manter a
     * interface responsiva. A etapa de votação só avança depois
     * que a gravação termina com sucesso.
     *
     * Em caso de falha, o eleitor permanece na etapa atual.
     *
     * @param cargo cargo ao qual o voto confirmado pertence.
     */
    private void registrarVoto(Cargo cargo) {

        TipoVoto tipo;
        String numeroVoto = numero.toString();

        // Define o tipo do voto de acordo com o estado da entrada.
        if (votoBranco) {
            tipo = TipoVoto.BRANCO;
            numeroVoto = "";
        } else if (candidatoEncontrado == null) {
            tipo = TipoVoto.NULO;
        } else {
            tipo = TipoVoto.NOMINAL;
        }

        // Votos brancos e nulos não possuem dados de candidato.
        Candidato candidato = tipo == TipoVoto.NOMINAL
                ? candidatoEncontrado
                : null;

        // Cria o registro que será enviado à implementação do banco.
        Voto voto = new Voto(
                cargo,
                numeroVoto,
                tipo,
                candidato == null ? null : candidato.getNome(),
                candidato == null ? null : candidato.getNumero(),
                candidato == null ? null : candidato.getPartido().getNome(),
                candidato == null ? null : candidato.getPartido().getSigla()
        );

        // Bloqueia novas ações enquanto o banco processa a gravação.
        salvando = true;
        mensagemLabel.setText("REGISTRANDO VOTO...");
        atualizarTela();

        // Executa a operação de banco fora da thread da interface.
        SwingWorker<Void, Void> tarefa = new SwingWorker<>() {

            /**
             * Executa a gravação em segundo plano.
             *
             * @return null, pois a operação não produz um valor de retorno.
             * @throws Exception caso o banco não consiga salvar o voto.
             */
            @Override
            protected Void doInBackground() throws Exception {
                banco.salvarVoto(voto);
                return null;
            }

            /**
             * Trata o resultado da gravação na thread da interface.
             *
             * Se a gravação for concluída, adiciona o voto à lista local
             * e avança para o próximo cargo. Se ocorrer uma falha,
             * apresenta o erro e mantém a etapa atual.
             */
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
                            "Não foi possível salvar o voto.\n"
                                    + "O voto não foi avançado.\n\n"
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

    /**
     * Avança a votação para o próximo cargo.
     *
     * Limpa os dados da entrada atual e incrementa o índice da etapa.
     * Quando não existem mais cargos no enum, marca a votação como
     * concluída e apresenta a mensagem de encerramento.
     */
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

    /**
     * Atualiza os textos e informações apresentados na interface.
     *
     * Considera o estado atual da votação para mostrar o cargo,
     * os dígitos digitados, os dados do candidato ou mensagens
     * de voto em branco, salvamento, número não encontrado
     * e encerramento da votação.
     */
    private void atualizarTela() {

        // Limpa os dados anteriores antes de apresentar o estado atual.
        nomeLabel.setText("");
        partidoLabel.setText("");
        mensagemLabel.setText("");

        // Apresenta o estado final quando todos os cargos foram votados.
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

        // Atualiza a quantidade de campos conforme o cargo atual.
        atualizarDigitos(
                numero.toString(),
                cargo.getQtdDigitos()
        );

        // Apresenta a mensagem correspondente ao estado da votação.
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

    /**
     * Reconstrói os campos visuais utilizados para exibir os dígitos.
     *
     * Remove os campos anteriores e cria a quantidade necessária
     * para o cargo atual. Os dígitos já informados são exibidos
     * e os espaços restantes permanecem vazios.
     *
     * @param numero sequência de dígitos digitada até o momento.
     * @param quantidade quantidade total de campos que devem aparecer.
     */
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

    /**
     * Retorna os votos registrados durante a execução da urna.
     *
     * A lista é disponibilizada como não modificável para impedir
     * que outras partes do programa alterem diretamente os registros
     * mantidos pela interface.
     *
     * @return visão não modificável da lista de votos.
     */
    public List<Voto> getVotos() {
        return Collections.unmodifiableList(votos);
    }
}
