public class SciFi extends Bok {

    public SciFi(int id, String titel, String forfattare) {
        super(id, titel, forfattare);
    }

    @Override
    public String getKategori() { return "Sci-fi"; }

    @Override
    public int getLanetid() { return 21; }
}
