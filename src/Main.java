public class Main {

    public static void main(String[] args) {

        Bibliotek fantasy = new Fantasy();
        Bibliotek scifi = new SciFi();

        // 1. Previous demo flow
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

        // 2. Your interactive menu afterwards
        InputHelper input = new InputHelper();

        boolean running = true;

        while (running) {

            System.out.println("\n=== BIBLIOTEK ===");
            System.out.println("1. Visa Fantasy");
            System.out.println("2. Visa SciFi");
            System.out.println("3. Personalinloggning");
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

                    String password = input.readText("Lösenord: ");

                    if (password.equals("admin123")) {

                        System.out.println("Inloggning lyckades.");

                        boolean staffMenu = true;

                        while (staffMenu) {

                            System.out.println("\n=== PERSONAL ===");
                            System.out.println("1. Lägg till bok");
                            System.out.println("2. Ändra bok");
                            System.out.println("3. Ta bort bok");
                            System.out.println("4. Visa Fantasy");
                            System.out.println("5. Visa SciFi");
                            System.out.println("0. Logga ut");

                            int staffChoice = input.readInt("Välj: ");

                            switch (staffChoice) {

                                case 1:

                                    String nyBok =
                                            input.readText("Titel på ny bok: ");

                                    fantasy.laggTillBok(nyBok);
                                    break;

                                case 2:

                                    String gammalTitel =
                                            input.readText("Nuvarande titel: ");

                                    String nyTitel =
                                            input.readText("Ny titel: ");

                                    fantasy.andraBok(gammalTitel, nyTitel);
                                    break;

                                case 3:

                                    String taBort =
                                            input.readText("Titel att ta bort: ");

                                    fantasy.taBortBok(taBort);
                                    break;

                                case 4:
                                    fantasy.visaBocker();
                                    break;

                                case 5:
                                    scifi.visaBocker();
                                    break;

                                case 0:
                                    System.out.println("Utloggad.");
                                    staffMenu = false;
                                    break;

                                default:
                                    System.out.println("Ogiltigt val.");
                            }
                        }

                    } else {
                        System.out.println("Fel lösenord.");
                    }

                    break;

                case 0:
                    System.out.println("Programmet avslutas.");
                    running = false;
                    break;

                default:
                    System.out.println("Ogiltigt val.");
            }
        }
    }
}