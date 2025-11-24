import java.io.*;

public class Zadatak {

    public static void main(String[] args) {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            System.out.println("Unesi podatak:");
            String unos = br.readLine();

            // 1. Upis u prvu datoteku
            File original = new File("unos.txt");
            try (FileWriter izlaz = new FileWriter(original)) {
                izlaz.write(unos);
            }

            // 2. Kopiranje u drugu datoteku
            File kopija = new File("kopijaUnos.txt");
            try (
                    FileReader fr = new FileReader(original);
                    FileWriter fw = new FileWriter(kopija)
            ) {
                int c;
                while ((c = fr.read()) != -1) {
                    fw.write(c);
                }
            }

            System.out.println("Datoteka spremljena i kopirana!");

        } catch (IOException e) {
            System.out.println("Dogodila se greška: " + e.getMessage());
        }
    }
}
