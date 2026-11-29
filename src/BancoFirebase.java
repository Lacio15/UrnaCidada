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
 * Persistência em nuvem utilizando Firebase Firestore.
 *
 * A credencial deve ser configurada fora do código por meio de
 * GOOGLE_APPLICATION_CREDENTIALS, apontando para o JSON da conta de serviço.
 */
public class BancoFirebase implements BancoDados {

    private final Firestore banco;

    public BancoFirebase() throws Exception {
        if (FirebaseApp.getApps().isEmpty()) {
            GoogleCredentials credenciais =
                    GoogleCredentials.getApplicationDefault();

            FirebaseOptions opcoes = FirebaseOptions.builder()
                    .setCredentials(credenciais)
                    .build();

            FirebaseApp.initializeApp(opcoes);
        }

        banco = FirestoreClient.getFirestore();
    }

    @Override
    public void salvarVoto(Voto voto) throws Exception {
        Map<String, Object> dados = new HashMap<>();

        dados.put("cargo", voto.getCargo().getDescricao());
        dados.put("cargoCodigo", voto.getCargo().name());
        dados.put("numeroDigitado", voto.getNumeroDigitado());
        dados.put("tipoVoto", voto.getTipoVoto().name());
        dados.put("nomeCandidato", voto.getNomeCandidato());
        dados.put("numeroCandidato", voto.getNumeroCandidato());
        dados.put("nomePartido", voto.getNomePartido());
        dados.put("siglaPartido", voto.getSiglaPartido());
        dados.put("dataHora", FieldValue.serverTimestamp());

        banco.collection("votos").add(dados).get();
    }

    @Override
    public List<Voto> listarVotos() throws Exception {
        List<Voto> votos = new ArrayList<>();

        for (QueryDocumentSnapshot documento :
                banco.collection("votos").get().get().getDocuments()) {

            votos.add(converterVoto(documento));
        }

        return votos;
    }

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

    @Override
    public void close() throws Exception {
        banco.close();
    }
}