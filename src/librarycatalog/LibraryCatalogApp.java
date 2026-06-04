package librarycatalog;

import java.util.Scanner;

/**
 * Main application class for testing the Generic Library Catalog.
 */

public class LibraryCatalogApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Catalog<LibraryItem> catalog = new Catalog<>();

        // Sample test items

        catalog.addItem(new Book("Java Programming", "John Smith", 101));
        catalog.addItem(new DVD("Inception", "Christopher Nolan", 102));
        catalog.addItem(new Magazine("Tech Monthly", "Editorial Team", 103));

        int choice;

        do {

            System.out.println("\n===== Generic Library Catalog =====");
            System.out.println("1. View Catalog");
            System.out.println("2. Add Item");
            System.out.println("3. Remove Item");
            System.out.println("4. Retrieve Item");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:
                catalog.displayCatalog();
                break;

            case 2:

                System.out.print("Enter item type (Book/DVD/Magazine): ");
                String type = scanner.nextLine();

                System.out.print("Enter title: ");
                String title = scanner.nextLine();

                System.out.print("Enter author: ");
                String author = scanner.nextLine();

                System.out.print("Enter item ID: ");
                int itemID = scanner.nextInt();
                scanner.nextLine();

                if (type.equalsIgnoreCase("Book")) {
                    catalog.addItem(new Book(title, author, itemID));
                } else if (type.equalsIgnoreCase("DVD")) {
                    catalog.addItem(new DVD(title, author, itemID));
                } else if (type.equalsIgnoreCase("Magazine")) {
                    catalog.addItem(new Magazine(title, author, itemID));
                } else {
                    System.out.println("Invalid item type.");
                }

                break;

            case 3:

                System.out.print("Enter item ID to remove: ");
                int removeID = scanner.nextInt();

                catalog.removeItem(removeID);

                break;

            case 4:

                System.out.print("Enter item ID to retrieve: ");
                int retrieveID = scanner.nextInt();

                LibraryItem item = catalog.retrieveItem(retrieveID);

                if (item != null) {
                    System.out.println("Item Found:");
                    System.out.println(item);
                } else {
                    System.out.println("Item not found.");
                }

                break;

            case 5:
                System.out.println("Exiting program...");
                break;

            default:
                System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }
}