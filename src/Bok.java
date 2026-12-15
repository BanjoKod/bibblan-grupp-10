public class Bok {
    private final int id;
    private final String titel;
    private final String forfattare;

    public Bok(int id, String titel, String forfattare) {
        this.id = id;
        this.titel = titel;
        this.forfattare = forfattare;
    }

    public int getId() { return id; }
    public String getTitel() { return titel; }
    public String getForfattare() { return forfattare; }

    @Override
    public String toString() {
        return "[" + id + "] " + titel + " - " + forfattare;
    }
}