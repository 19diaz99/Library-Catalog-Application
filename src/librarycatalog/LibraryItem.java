package librarycatalog;

/**
 * Generic base class representing a library item.
 */

public class LibraryItem {

    private String title;
    private String author;
    private int itemID;

    /**
     * Constructor for LibraryItem.
     *
     * @param title  Title of the item
     * @param author Author of the item
     * @param itemID Unique item ID
     */

    public LibraryItem(String title, String author, int itemID) {
        this.title = title;
        this.author = author;
        this.itemID = itemID;
    }

    // Getters

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getItemID() {
        return itemID;
    }

    @Override
    public String toString() {
        return "Item ID: " + itemID + ", Title: " + title + ", Author: " + author;
    }
}