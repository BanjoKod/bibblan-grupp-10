import java.util.ArrayList;
import java.util.List;

public abstract class Bibliotek {
    protected List<Bok> bocker = new ArrayList<>();
    private List<Bok> utlanade = new ArrayList<>();
    public abstract String getKategori();
    public abstract int getLanetid();

    public void visaBocker() {
        System.out.println("=== " + getKategori() + " ===");
        for (Bok bok : bocker) {
            String status = utlanade.contains(bok) ? " - UTLÅNAD" : "";
            System.out.println("- " + bok + status);
        }
    }

    private Bok hittaBok(int id) {
        for (Bok bok : bocker) {
            if (bok.getId() == id) {
                return bok;
            }
        }
        return null;
    }

    public void lana(int id) {
        Bok bok = hittaBok(id);
        if (bok == null) {
            System.out.println("Bok med id " + id + " finns inte i " + getKategori() + ".");
        } else if (utlanade.contains(bok)) {
            System.out.println("\"" + bok.getTitel() + "\" är redan utlånad.");
        } else {
            utlanade.add(bok);
            System.out.println("Du lånade \"" + bok.getTitel() + "\" i " + getLanetid() + " dagar.");
        }
    }

    public void lamnaTillbaka(int id) {
        Bok bok = hittaBok(id);
        if (bok != null && utlanade.remove(bok)) {
            System.out.println("\"" + bok.getTitel() + "\" är återlämnad.");
        } else {
            System.out.println("Bok med id " + id + " var inte utlånad.");
        }
    }
}