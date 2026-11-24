import javax.swing.SwingUtilities;
import java.io.FileInputStream;
import java.util.List;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class Main {

    public static void main(String[] args) {

        Firestore banco = conectarFirebase();

        if (banco == null) {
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

                new Candidato(
                        "Lara Monteiro", "13",
                        pma, Cargo.PRESIDENTE
                ),

                new Candidato(
                        "Bruno Azevedo", "1301",
                        pma, Cargo.DEPUTADO
                ),

                new Candidato(
                        "Camila Nunes", "1302",
                        pma, Cargo.DEPUTADO
                ),

                new Candidato(
                        "Rafael Dantas", "27",
                        pci, Cargo.PRESIDENTE
                ),

                new Candidato(
                        "Helena Prado", "2701",
                        pci, Cargo.DEPUTADO
                ),

                new Candidato(
                        "Caio Tavares", "2702",
                        pci, Cargo.DEPUTADO
                ),

                new Candidato(
                        "Marina Valença", "38",
                        pce, Cargo.PRESIDENTE
                ),

                new Candidato(
                        "Diego Farias", "3801",
                        pce, Cargo.DEPUTADO
                ),

                new Candidato(
                        "Beatriz Lemos", "3802",
                        pce, Cargo.DEPUTADO
                ),

                new Candidato(
                        "André Vasconcelos", "49",
                        pct, Cargo.PRESIDENTE
                ),

                new Candidato(
                        "Júlia Barreto", "4901",
                        pct, Cargo.DEPUTADO
                ),

                new Candidato(
                        "Mateus Rocha", "4902",
                        pct, Cargo.DEPUTADO
                )
        );

        SwingUtilities.invokeLater(() -> {

            UrnaFrame urna = new UrnaFrame(candidatos, banco);

            urna.setVisible(true);

        });
    }

    private static Firestore conectarFirebase() {

        String caminhoJson =
                "C:/firebase key/urnacidada-59a11-firebase-adminsdk-fbsvc-543d67f5d6.json";

        try (FileInputStream arquivo =
                     new FileInputStream(caminhoJson)) {

            GoogleCredentials credenciais =
                    GoogleCredentials.fromStream(arquivo);

            FirebaseOptions opcoes = FirebaseOptions.builder()
                    .setCredentials(credenciais)
                    .build();

            FirebaseApp.initializeApp(opcoes);

            Firestore banco = FirestoreClient.getFirestore();

            System.out.println("Firebase conectado com sucesso!");

            return banco;

        } catch (Exception e) {

            System.out.println("Erro ao conectar com Firebase:");
            e.printStackTrace();

            return null;
        }
    }
}