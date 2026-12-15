public class Fantasy extends Bibliotek {

    public Fantasy() {
        bocker.add(new Bok(1, "Sagan om ringen", "Tolkien"));
        bocker.add(new Bok(2, "Harry Potter", "J.K. Rowling"));
    }

    @Override
    public String getKategori() { return "Fantasy"; }

    @Override
    public int getLanetid() { return 28; }
}