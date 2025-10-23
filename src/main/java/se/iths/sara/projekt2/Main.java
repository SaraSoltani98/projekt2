package se.iths.sara.projekt2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();
        Book minBook = new Book("001", "Java till nybörjare", "Jätte bra bok", 199.0, "Johan A", "99999000");
        Electronics minElectronics = new Electronics("0010", "Mobiltelefon", "Smartphone", 2999.0, "Samsung A17", 0.02, "vit");
        Clothing minClothing = new Clothing("0020", "Barnkläde", "Tröja", 99.0, "Medium", "Blå", "Bomull", "H&M", "Pojkar", "Sommar");

        products.add(minBook);
        products.add(minElectronics);
        products.add(minClothing);

        boolean running = true;

        while (running) {
            System.out.println("****************************");
            System.out.println("        Webbshop Meny");
            System.out.println("****************************");
            System.out.println("1) Lägg till produkt");
            System.out.println("2) Lista alla produkter");
            System.out.println("3) Visa produkt via artikelnummer");
            System.out.println("0) Avsluta");
            System.out.print("Välj ett alternativ: ");


            String input = scanner.nextLine();
            switch (input) {

                case "1":
                    addProductFlow(products);
                    break;
                case "2":
                    if (products.isEmpty()) {
                        System.out.println("Inga produkter finns ännu.");
                    } else {
                        System.out.println("\n--- Alla produkter ---");
                        for (Product p : products) {
                            System.out.println(p);
                            System.out.println("----------------------");
                        }
                    }
                    break;
                case "3":
                    System.out.print("Ange artikelnummer: ");
                    String artikelnummer = scanner.nextLine().trim();

                    Product found = null;
                    for (Product p : products) {
                        if (p.getArticleNumber().equalsIgnoreCase(artikelnummer)) { // robust
                            found = p;
                            break;
                        }
                    }


                    if (found != null) {
                        System.out.println("\nProdukt hittad:\n" + found);
                    } else {
                        System.out.println("Ingen produkt med artikelnummer " + artikelnummer + " hittades.");
                    }
                    break;

                case "0":
                    running = false;
                    System.out.print("Avsluta");
                    break;

                default:
                    System.out.println("Fel val, försök igen");
            }
        }


    }

    private static void addProductFlow(List<Product> products) {
        System.out.println("\nVälj kategori:");
        System.out.println("1) Bok");
        System.out.println("2) Elektronik");
        System.out.println("3) Kläder");
        System.out.print("Val: ");
        String choice = scanner.nextLine().trim();


        String articleNumber = readNonEmpty("Artikelnummer: ");
        for (Product pr : products) {
            if (pr.getArticleNumber().equalsIgnoreCase(articleNumber)) {
                System.out.println("Artikelnummer finns redan. Avbryter.");
                return;
            }
        }
        String title = readNonEmpty("Titel: ");
        String description = readNonEmpty("Beskrivning: ");
        double price = readDouble("Pris (kr): ");

        switch (choice) {
            case "1": {
                // Extra fält för Bok
                String author = readNonEmpty("Författare: ");
                String isbn = readNonEmpty("ISBN: ");
                Product p = new Book(articleNumber, title, description, price, author, isbn);
                products.add(p);
                System.out.println("Bok tillagd!");
                break;
            }
            case "2": {
                // Extra fält för Elektronik
                String model = readNonEmpty("Modell: ");
                double weight = readDouble("Vikt (kg): ");
                String color = readNonEmpty("Färg: ");
                Product p = new Electronics(articleNumber, title, description, price, model, weight, color);
                products.add(p);
                System.out.println("Elektronik tillagd!");
                break;
            }
            case "3": {
                // Extra fält för Kläder
                String size = readNonEmpty("Storlek: ");
                String color = readNonEmpty("Färg: ");
                String material = readNonEmpty("Material: ");
                String brand = readNonEmpty("Märke: ");
                String gender = readNonEmpty("Målgrupp (t.ex. Herr/Dam/Barn): ");
                String season = readNonEmpty("Säsong: ");
                Product p = new Clothing(articleNumber, title, description, price, size, color, material, brand, gender, season);
                products.add(p);
                System.out.println("Klädesplagg tillagt!");
                break;
            }
            default:
                System.out.println("Ogiltigt val. Ingen produkt skapades.");
        }
    }


    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Får inte vara tomt, försök igen.");
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett tal, t.ex. 199.0");
            }
        }
    }


}



