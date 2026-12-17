import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Bok> bocker = new ArrayList<>();
        bocker.add(new Fantasy(1, "Sagan om ringen", "Tolkien"));
        bocker.add(new Fantasy(2, "Harry Potter", "J.K. Rowling"));
        bocker.add(new SciFi(3, "Dune", "Frank Herbert"));

        visaBocker(bocker);

        System.out.println();
        System.out.println("=== Lånar och lämnar tillbaka ===");
        Bok dune = hitta(bocker, 3);
        Bok ringen = hitta(bocker, 1);

        dune.lana();
        dune.lana();
        ringen.lana();

        System.out.println();
        visaBocker(bocker);

        dune.lamnaTillbaka();
    }

    private static void visaBocker(List<Bok> bocker) {
        for (Bok bok : bocker) {
            System.out.println("- " + bok);
        }
    }

    private static Bok hitta(List<Bok> bocker, int id) {
        for (Bok bok : bocker) {
            if (bok.getId() == id) {
                return bok;
            }
        }
        return null;
    }
}
