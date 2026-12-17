import java.util.ArrayList;
import java.util.List;

public class Boklista {

    private final List<Bok> bocker = new ArrayList<>();

    public Boklista() {
        bocker.add(new Fantasy(1, "Sagan om ringen", "Tolkien"));
        bocker.add(new Fantasy(2, "Harry Potter", "J.K. Rowling"));
        bocker.add(new SciFi(3, "Dune", "Frank Herbert"));
        bocker.add(new SciFi(4, "1984", "George Orwell"));
    }

    public List<Bok> getBocker() {
        return bocker;
    }

    public void visaAllaBocker() {
        for (Bok bok : bocker) {
            System.out.println(bok);
            System.out.println("Lånetid: " + bok.getLanetid() + " dagar");
            System.out.println();
        }
    }
}