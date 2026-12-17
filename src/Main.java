public class Main {
    public static void main(String[] args) {
        Bibliotek fantasy = new Fantasy();
        Bibliotek scifi = new SciFi();

        fantasy.visaBocker();
        System.out.println();
        scifi.visaBocker();

        System.out.println("\n=== Lånar och lämnar tillbaka ===");
        scifi.lana("Dune - Frank Herbert");
        scifi.lana("Dune - Frank Herbert");
        fantasy.lana("Sagan om ringen - Tolkien");

        System.out.println();
        scifi.visaBocker();

        scifi.lamnaTillbaka("Dune - Frank Herbert");
    }
}