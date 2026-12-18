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



    public Bok hittaBok(String titel) {
        for (Bok bok : bocker) {
            if (bok.getTitel().equalsIgnoreCase(titel)) {
                return bok;
            }
        }
        return null;
    }

    public void visaKategori(String kategori) {
        for (Bok bok : bocker) {
            if (bok.getKategori().equalsIgnoreCase(kategori)) {
                System.out.println(bok);
                System.out.println("Lånetid: " + bok.getLanetid() + " dagar");
                System.out.println();
            }
        }
    }

    public void laggTillBok(Bok nyBok) {
        bocker.add(nyBok);
        System.out.println("La till: " + nyBok);
    }

    public void andraBok(String gammalTitel, String nyTitel) {
        for (int i = 0; i < bocker.size(); i++) {
            Bok gammal = bocker.get(i);
            if (gammal.getTitel().equalsIgnoreCase(gammalTitel)) {
                Bok uppdaterad;
                if (gammal instanceof Fantasy) {
                    uppdaterad = new Fantasy(gammal.getId(), nyTitel, gammal.getForfattare());
                } else if (gammal instanceof SciFi) {
                    uppdaterad = new SciFi(gammal.getId(), nyTitel, gammal.getForfattare());
                } else {
                    System.out.println("Okänd boktyp.");
                    return;
                }
                bocker.set(i, uppdaterad);
                System.out.println("Uppdaterade titel till \"" + nyTitel + "\".");
                return;
            }
        }
        System.out.println("Hittade ingen bok med titeln \"" + gammalTitel + "\".");
    }

    public void taBortBok(String titel) {
        Bok bok = hittaBok(titel);
        if (bok != null && bocker.remove(bok)) {
            System.out.println("Tog bort \"" + bok.getTitel() + "\".");
        } else {
            System.out.println("Hittade ingen bok med titeln \"" + titel + "\".");
        }
    }


    public void sokBocker(String sokord) {
        boolean hittad = false;

        String sok = sokord.toLowerCase();

        for (Bok bok : bocker) {
            String titel = bok.getTitel().toLowerCase();
            String forfattare = bok.getForfattare().toLowerCase();

            if (titel.contains(sok) || forfattare.contains(sok)) {
                System.out.println(bok);
                hittad = true;
            }
        }

        if (!hittad) {
            System.out.println("Inga böcker hittades.");
        }
    }





}