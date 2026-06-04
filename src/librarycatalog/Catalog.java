package librarycatalog;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic catalog class for storing library items.
 *
 * @param <T> Generic type extending LibraryItem
 */

public class Catalog<T extends LibraryItem> {

    private List<T> items;

    /**
     * Constructor initializes catalog list.
     */

    public Catalog() {
        items = new ArrayList<>();
    }

    /**
     * Adds a new item to the catalog.
     *
     * @param item Item to add
     */

    public void addItem(T item) {
        items.add(item);
        System.out.println(item.getTitle() + " added successfully.");
    }

    /**
     * Removes an item by item ID.
     *
     * @param itemID ID of item to remove
     */

    public void removeItem(int itemID) {

        boolean removed = false;

        for (T item : items) {
            if (item.getItemID() == itemID) {
                items.remove(item);
                System.out.println(item.getTitle() + " removed successfully.");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("Error: Item with ID " + itemID + " not found.");
        }
    }

    /**
     * Displays all catalog items.
     */

    public void displayCatalog() {

        if (items.isEmpty()) {
            System.out.println("Catalog is currently empty.");
            return;
        }

        System.out.println("\nCurrent Catalog:");
        for (T item : items) {
            System.out.println(item);
        }
    }

    /**
     * Retrieves an item by ID.
     *
     * @param itemID Item ID
     * @return Matching item or null
     */

    public T retrieveItem(int itemID) {

        for (T item : items) {
            if (item.getItemID() == itemID) {
                return item;
            }
        }

        return null;
    }
}