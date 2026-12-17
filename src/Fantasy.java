public class Fantasy extends Bok {

    public Fantasy(int id, String titel, String forfattare) {
        super(id, titel, forfattare);
    }

    @Override
    public String getKategori() { return "Fantasy"; }

    @Override
    public int getLanetid() { return 28; }
}
