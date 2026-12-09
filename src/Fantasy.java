public class Fantasy extends Bibliotek {

    public Fantasy() {
        bocker.add("Sagan om ringen - Tolkien");
        bocker.add("Harry Potter - J.K. Rowling");
    }

    @Override
    public String getKategori() { return "Fantasy"; }

    @Override
    public int getLanetid() { return 28; }
}