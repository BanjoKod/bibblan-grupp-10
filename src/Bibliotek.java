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

    public void laggTillBok(String titel) {

        if (titel == null || titel.trim().isEmpty()) {
            System.out.println("Ogiltig titel.");
            return;
        }

        bocker.add(titel);
        System.out.println("Boken lades till.");
    }

    public void taBortBok(String titel) {

        if (bocker.remove(titel)) {
            System.out.println("Boken togs bort.");
        } else {
            System.out.println("Boken finns inte.");
        }
    }


    public void andraBok(String gammalTitel, String nyTitel) {

        int index = bocker.indexOf(gammalTitel);

        if (index == -1) {
            System.out.println("Boken finns inte.");
            return;
        }

        if (nyTitel == null || nyTitel.trim().isEmpty()) {
            System.out.println("Ogiltig titel.");
            return;
        }

        bocker.set(index, nyTitel);
        System.out.println("Boken uppdaterades.");
    }
}