import java.util.List;


public interface BancoDados extends AutoCloseable {

    void salvarVoto(Voto voto) throws Exception;

    List<Voto> listarVotos() throws Exception;

    @Override
    void close() throws Exception;
}