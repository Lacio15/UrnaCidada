import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.cloud.firestore.FieldValue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementa o armazenamento dos votos utilizando Firebase Firestore.
 *
 * Inicializa o Firebase com as credenciais padrão disponíveis
 * no ambiente e utiliza a coleção "votos" para persistir os registros.
 * A classe implementa a mesma interface BancoDados utilizada pelo
 * armazenamento SQLite, permitindo alternar entre as duas opções.
 */
public class BancoFirebase implements BancoDados {

    // Cliente utilizado para acessar o banco Cloud Firestore.
    private final Firestore banco;

    /**
     * Inicializa o acesso ao Firebase e obtém a instância do Firestore.
     *
     * Caso ainda não exista uma aplicação Firebase inicializada,
     * carrega as credenciais padrão do ambiente e cria a configuração.
     * Em seguida, obtém o cliente do Firestore.
     *
     * @throws Exception caso as credenciais ou a inicialização falhem.
     */
    public BancoFirebase() throws Exception {

        // Evita inicializar novamente o Firebase se já houver
        // uma instância ativa na aplicação.
        if (FirebaseApp.getApps().isEmpty()) {

            // Obtém as credenciais padrão, normalmente configuradas
            // pela variável de ambiente GOOGLE_APPLICATION_CREDENTIALS.
            GoogleCredentials credenciais =
                    GoogleCredentials.getApplicationDefault();

            FirebaseOptions opcoes = FirebaseOptions.builder()
                    .setCredentials(credenciais)
                    .build();

            FirebaseApp.initializeApp(opcoes);
        }

        // Recupera o cliente para executar operações no Firestore.
        banco = FirestoreClient.getFirestore();
    }

    /**
     * Salva um voto na coleção "votos" do Firestore.
     *
     * Converte os dados do objeto Voto em um mapa de campos,
     * registra a data e hora pelo servidor e aguarda a conclusão
     * da operação de inclusão do documento.
     *
     * @param voto objeto contendo os dados do voto.
     * @throws Exception caso ocorra uma falha ao gravar no Firestore.
     */
    @Override
    public void salvarVoto(Voto voto) throws Exception {
        Map<String, Object> dados = new HashMap<>();

        // Converte os atributos do voto em campos do documento.
        dados.put("cargo", voto.getCargo().getDescricao());
        dados.put("cargoCodigo", voto.getCargo().name());
        dados.put("numeroDigitado", voto.getNumeroDigitado());
        dados.put("tipoVoto", voto.getTipoVoto().name());
        dados.put("nomeCandidato", voto.getNomeCandidato());
        dados.put("numeroCandidato", voto.getNumeroCandidato());
        dados.put("nomePartido", voto.getNomePartido());
        dados.put("siglaPartido", voto.getSiglaPartido());

        // Solicita ao Firestore que preencha o horário no servidor.
        dados.put("dataHora", FieldValue.serverTimestamp());

        // Adiciona um documento à coleção e aguarda sua conclusão.
        banco.collection("votos").add(dados).get();
    }

    /**
     * Recupera os documentos da coleção "votos".
     *
     * Percorre os documentos retornados pelo Firestore e converte
     * cada um em um objeto Voto por meio do método converterVoto().
     *
     * @return lista com os votos recuperados da coleção.
     * @throws Exception caso a consulta ou a conversão falhe.
     */
    @Override
    public List<Voto> listarVotos() throws Exception {
        List<Voto> votos = new ArrayList<>();

        for (QueryDocumentSnapshot documento :
                banco.collection("votos").get().get().getDocuments()) {

            votos.add(converterVoto(documento));
        }

        return votos;
    }

    /**
     * Converte um documento do Firestore em um objeto Voto.
     *
     * Recupera os campos armazenados no documento e converte
     * os códigos de cargo e tipo de voto para suas enumerações.
     *
     * @param documento documento retornado pela consulta ao Firestore.
     * @return objeto Voto reconstruído com os dados do documento.
     */
    private Voto converterVoto(DocumentSnapshot documento) {
        Map<String, Object> dados = documento.getData();

        return new Voto(
                Cargo.valueOf((String) dados.get("cargoCodigo")),
                (String) dados.get("numeroDigitado"),
                TipoVoto.valueOf((String) dados.get("tipoVoto")),
                (String) dados.get("nomeCandidato"),
                (String) dados.get("numeroCandidato"),
                (String) dados.get("nomePartido"),
                (String) dados.get("siglaPartido")
        );
    }

    /**
     * Encerra o cliente do Firestore.
     *
     * Libera os recursos associados à instância utilizada
     * pelo armazenamento Firebase.
     *
     * @throws Exception caso ocorra uma falha ao encerrar o cliente.
     */
    @Override
    public void close() throws Exception {
        banco.close();
    }
}
