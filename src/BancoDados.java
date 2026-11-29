import java.util.List;

/**
 * Contrato comum para os mecanismos de persistência da Urna Cidadã.
 */
public interface BancoDados extends AutoCloseable {

    void salvarVoto(Voto voto) throws Exception;

    List<Voto> listarVotos() throws Exception;

    @Override
    void close() throws Exception;
}