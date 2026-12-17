public class Main {

    public static void main(String[] args) {

        Boklista boklista = new Boklista();
        InputHelper input = new InputHelper();

        // 1. Previous demo flow adapted to Boklista and Bok
        boklista.visaAllaBocker();

        System.out.println("=== Lånar och lämnar tillbaka ===");
        Bok dune = boklista.hittaBok("Dune");
        if (dune != null) {
            dune.lana();
            dune.lana(); // visar att den redan är utlånad
        }

        Bok sagan = boklista.hittaBok("Sagan om ringen");
        if (sagan != null) {
            sagan.lana();
        }

        System.out.println();
        boklista.visaAllaBocker();

        if (dune != null) {
            dune.lamnaTillbaka();
        }

        // 2. Interactive menu afterwards
        boolean running = true;
        int nextId = boklista.getBocker().size() + 1;

        while (running) {

            System.out.println("\n=== BIBLIOTEK ===");
            System.out.println("1. Visa Fantasy");
            System.out.println("2. Visa SciFi");
            System.out.println("3. Personalinloggning");
            System.out.println("4. Sök på titel");
            System.out.println("5. Fritextsökning (titel och författare)");
            System.out.println("0. Avsluta");

            int choice = input.readInt("Välj: ");

            switch (choice) {

                case 1:
                    boklista.visaKategori("Fantasy");
                    break;

                case 2:
                    boklista.visaKategori("SciFi");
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
                                    String kategori = input.readText("Kategori (Fantasy/SciFi): ");
                                    String nyBokTitel = input.readText("Titel på ny bok: ");
                                    String forfattare = input.readText("Författare: ");

                                    if (kategori.equalsIgnoreCase("Fantasy")) {
                                        boklista.laggTillBok(new Fantasy(nextId++, nyBokTitel, forfattare));
                                    } else if (kategori.equalsIgnoreCase("SciFi")) {
                                        boklista.laggTillBok(new SciFi(nextId++, nyBokTitel, forfattare));
                                    } else {
                                        System.out.println("Ogiltig kategori. Skriv Fantasy eller SciFi.");
                                    }
                                    break;

                                case 2:
                                    String gammalTitel = input.readText("Nuvarande titel: ");
                                    String nyTitel = input.readText("Ny titel: ");
                                    boklista.andraBok(gammalTitel, nyTitel);
                                    break;

                                case 3:
                                    String taBort = input.readText("Titel att ta bort: ");
                                    boklista.taBortBok(taBort);
                                    break;

                                case 4:
                                    boklista.visaKategori("Fantasy");
                                    break;

                                case 5:
                                    boklista.visaKategori("SciFi");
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

                case 4:
                    sok(boklista, input.readText("Titel eller del av titel: "), false);
                    break;

                case 5:
                    sok(boklista, input.readText("Sökord: "), true);
                    break;

                case 0:
                    System.out.println("Programmet avslutas.");
                    running = false;
                    break;

                default:
                    System.out.println("Ogiltigt val.");
            }

        if (dune != null) {
            dune.lamnaTillbaka();
        }

        // 2. Interactive menu afterwards
        boolean running = true;
        int nextId = boklista.getBocker().size() + 1;

        while (running) {

            System.out.println("\n=== BIBLIOTEK ===");
            System.out.println("1. Visa Fantasy");
            System.out.println("2. Visa SciFi");
            System.out.println("3. Personalinloggning");
            System.out.println("0. Avsluta");

            int choice = input.readInt("Välj: ");

            switch (choice) {

                case 1:
                    boklista.visaKategori("Fantasy");
                    break;

                case 2:
                    boklista.visaKategori("SciFi");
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
                                    String kategori = input.readText("Kategori (Fantasy/SciFi): ");
                                    String nyBokTitel = input.readText("Titel på ny bok: ");
                                    String forfattare = input.readText("Författare: ");

                                    if (kategori.equalsIgnoreCase("Fantasy")) {
                                        boklista.laggTillBok(new Fantasy(nextId++, nyBokTitel, forfattare));
                                    } else if (kategori.equalsIgnoreCase("SciFi")) {
                                        boklista.laggTillBok(new SciFi(nextId++, nyBokTitel, forfattare));
                                    } else {
                                        System.out.println("Ogiltig kategori. Skriv Fantasy eller SciFi.");
                                    }
                                    break;

                                case 2:
                                    String gammalTitel = input.readText("Nuvarande titel: ");
                                    String nyTitel = input.readText("Ny titel: ");
                                    boklista.andraBok(gammalTitel, nyTitel);
                                    break;

                                case 3:
                                    String taBort = input.readText("Titel att ta bort: ");
                                    boklista.taBortBok(taBort);
                                    break;

                                case 4:
                                    boklista.visaKategori("Fantasy");
                                    break;

                                case 5:
                                    boklista.visaKategori("SciFi");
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