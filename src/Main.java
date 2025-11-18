import instrumen.AransemenLagu;
import instrumen.Instrumen;

public class Main {
    public static void main(String[] args) {

        //// BAGIAN SOAL: Membuat objek AransemenLagu
        AransemenLagu aransemen = new AransemenLagu("Everything u are");

        //// BAGIAN SOAL: Menjalankan method aturAransemen()
        aransemen.aturAransemen();

        //// BAGIAN SOAL: Anonymous class untuk improvisasi
        aransemen.improvisasi(new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Biola memainkan improvisasi dengan nada tinggi dan tempo 90 BPM untuk lagu '" 
                                   + judulLagu + "'");
            }
        });
    }
}

