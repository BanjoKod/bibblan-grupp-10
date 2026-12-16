public class Main {

    public static void main(String[] args) {

        Bibliotek fantasy = new Fantasy();
        Bibliotek scifi = new SciFi();

        InputHelper input = new InputHelper();

        boolean running = true;

        while (running) {

            System.out.println("\n=== BIBLIOTEK ===");
            System.out.println("1. Visa Fantasy");
            System.out.println("2. Visa SciFi");
            System.out.println("3. Lägg till bok");
            System.out.println("4. Ändra bok");
            System.out.println("5. Ta bort bok");
            System.out.println("0. Avsluta");

            int choice = input.readInt("Välj: ");

            switch (choice) {
                case 1:
                    fantasy.visaBocker();
                    break;

                case 2:
                    scifi.visaBocker();
                    break;


                case 3:
                    String nyBok = input.readText("Titel på ny bok: ");
                    fantasy.laggTillBok(nyBok);
                    break;

                case 4:
                    String gammalTitel = input.readText("Nuvarande titel: ");
                    String nyTitel = input.readText("Ny titel: ");

                    fantasy.andraBok(gammalTitel, nyTitel);
                    break;

                case 5:
                    String taBort = input.readText("Titel att ta bort: ");

                    fantasy.taBortBok(taBort);
                    break;

                case 0:
                    running = false;
                    break;
            }
        }
    }
}