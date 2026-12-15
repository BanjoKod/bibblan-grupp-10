public class SciFi extends Bibliotek {

    public SciFi() {
        bocker.add(new Bok(3, "Dune", "Frank Herbert"));
    }

    @Override
    public String getKategori() { return "Sci-fi"; }

    @Override
    public int getLanetid() { return 21; }
}