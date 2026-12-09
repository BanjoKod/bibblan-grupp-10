import java.util.ArrayList;
import java.util.List;

public abstract class Bibliotek {
    protected List<String> bocker = new ArrayList<>();
    private List<String> utlanade = new ArrayList<>();
    public abstract String getKategori();
    public abstract int getLanetid();

    public void visaBocker() {
        System.out.println("=== " + getKategori() + " ===");
        for (String bok : bocker) {
            String status = utlanade.contains(bok) ? " - UTLÅNAD" : "";
            System.out.println("- " + bok + status);
        }
    }

    public void lana(String titel) {
        if (!bocker.contains(titel)) {
            System.out.println("\"" + titel + "\" finns inte i " + getKategori() + ".");
        } else if (utlanade.contains(titel)) {
            System.out.println("\"" + titel + "\" är redan utlånad.");
        } else {
            utlanade.add(titel);
            System.out.println("Du lånade \"" + titel + "\" i " + getLanetid() + " dagar.");
        }
    }

    public void lamnaTillbaka(String titel) {
        if (utlanade.remove(titel)) {
            System.out.println("\"" + titel + "\" är återlämnad.");
        } else {
            System.out.println("\"" + titel + "\" var inte utlånad.");
        }
    }
}