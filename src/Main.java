import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Bibliotek> bibliotek = new ArrayList<>();
        bibliotek.add(new Fantasy());
        bibliotek.add(new SciFi());

        for (Bibliotek b : bibliotek) {
            b.visaBocker();
            System.out.println();
        }

        System.out.println("=== Lånar och lämnar tillbaka ===");
        Bibliotek scifi = hitta(bibliotek, "Sci-fi");
        Bibliotek fantasy = hitta(bibliotek, "Fantasy");

        scifi.lana("Dune - Frank Herbert");
        scifi.lana("Dune - Frank Herbert");
        fantasy.lana("Sagan om ringen - Tolkien");

        System.out.println();
        scifi.visaBocker();

        scifi.lamnaTillbaka("Dune - Frank Herbert");
    }

    private static Bibliotek hitta(List<Bibliotek> lista, String kategori) {
        for (Bibliotek b : lista) {
            if (b.getKategori().equals(kategori)) {
                return b;
            }
        }
        return null;
    }
}