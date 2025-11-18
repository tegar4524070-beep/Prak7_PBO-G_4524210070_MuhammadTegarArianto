package instrumen;
import java.util.ArrayList;

public class AransemenLagu {

    //// BAGIAN SOAL: Atribut judulLagu
    private String judulLagu;

    //// BAGIAN SOAL: Menyimpan objek instrumen (ArrayList)
    private ArrayList<Instrumen> daftarInstrumen = new ArrayList<>();

    //// BAGIAN SOAL: Constructor menerima judul lagu
    public AransemenLagu(String judulLagu) {
        this.judulLagu = judulLagu;
    }

    //// BAGIAN SOAL: Method aturAransemen()
    public void aturAransemen() {

        //// BAGIAN SOAL: Anonymous class instrumen 1 (Piano)
        Instrumen piano = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Piano memainkan melodi lembut '" + judulLagu + "' dengan tempo 80 BPM");
            }
        };

        //// BAGIAN SOAL: Anonymous class instrumen 2 (Gitar)
        Instrumen gitar = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Gitar memainkan ritme cepat '" + judulLagu + "' dengan tempo 120 BPM");
            }
        };

        //// BAGIAN SOAL: Anonymous class instrumen 3 (Drum)
        Instrumen drum = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Drum memainkan ketukan dinamis '" + judulLagu + "' dengan tempo 100 BPM");
            }
        };

        //// BAGIAN SOAL: Tambahkan ke dalam ArrayList
        daftarInstrumen.add(piano);
        daftarInstrumen.add(gitar);
        daftarInstrumen.add(drum);

        //// BAGIAN SOAL: Tampilkan hasil mainkan() dari semua instrumen
        System.out.println("=== Aransemen Lagu: " + judulLagu + " ===");
        for (Instrumen instrumen : daftarInstrumen) {
            instrumen.mainkan(judulLagu);
        }
    }

    //// BAGIAN SOAL: Method improvisasi() menerima Instrumen (anonymous class lain)
    public void improvisasi(Instrumen instrumenImprovisasi) {
        System.out.println("\n=== Bagian Improvisasi ===");
        instrumenImprovisasi.mainkan(judulLagu);
    }
}
