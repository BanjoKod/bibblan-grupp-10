public abstract class Bok {
    private final int id;
    private final String titel;
    private final String forfattare;
    private boolean utlanad = false;

    public Bok(int id, String titel, String forfattare) {
        this.id = id;
        this.titel = titel;
        this.forfattare = forfattare;
    }

    public abstract String getKategori();
    public abstract int getLanetid();

    public int getId() { return id; }
    public String getTitel() { return titel; }
    public String getForfattare() { return forfattare; }

    public void lana() {
        if (utlanad) {
            System.out.println("\"" + titel + "\" är redan utlånad.");
        } else {
            utlanad = true;
            System.out.println("Du lånade \"" + titel + "\" i " + getLanetid() + " dagar.");
        }
    }

    public void lamnaTillbaka() {
        if (utlanad) {
            utlanad = false;
            System.out.println("\"" + titel + "\" är återlämnad.");
        } else {
            System.out.println("\"" + titel + "\" var inte utlånad.");
        }
    }

    @Override
    public String toString() {
        String status = utlanad ? " - UTLÅNAD" : "";
        return "[" + id + "] " + titel + " - " + forfattare + " (" + getKategori() + ")" + status;
    }
}
