import java.util.List;

/**
 * Define o contrato de operações de armazenamento da aplicação.
 *
 * Esta interface permite que a urna utilize diferentes bancos
 * de dados sem precisar conhecer os detalhes de implementação.
 *
 * Atualmente, o projeto possui duas implementações:
 * BancoLocal, que utiliza SQLite, e BancoFirebase, que utiliza
 * o Cloud Firestore.
 *
 * A interface também estende AutoCloseable para permitir
 * o encerramento dos recursos utilizados pelo banco.
 */
public interface BancoDados extends AutoCloseable {

    /**
     * Salva um voto no banco de dados.
     *
     * Cada implementação deve definir como os dados serão
     * armazenados e como possíveis falhas serão tratadas.
     *
     * @param voto objeto contendo os dados do voto.
     * @throws Exception caso ocorra um erro durante o armazenamento.
     */
    void salvarVoto(Voto voto) throws Exception;

    /**
     * Recupera os votos armazenados no banco de dados.
     *
     * @return lista contendo os votos encontrados.
     * @throws Exception caso ocorra um erro durante a consulta.
     */
    List<Voto> listarVotos() throws Exception;

    /**
     * Encerra a conexão ou os recursos utilizados pelo banco.
     *
     * A implementação deve liberar os recursos que não serão
     * mais necessários após o encerramento da aplicação.
     *
     * @throws Exception caso ocorra um erro ao fechar os recursos.
     */
    @Override
    void close() throws Exception;
}
