package hust.soict.computerengineering.aims.cart;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Collections;

import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.exception.LimitExceededException;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }
    public void addMedia(Media media)
            throws LimitExceededException {

        if (media == null) {
            return;
        }

        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            throw new LimitExceededException(
                    "Cart is full. Maximum: "
                            + MAX_NUMBERS_ORDERED);
        }

        if (!itemsOrdered.contains(media)) {
            itemsOrdered.add(media);
            System.out.println("The media has been added.");
        } else {
            System.out.println(
                    "The media already exists in the cart.");
        }
    }
    public void removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println("The media has been removed successfully.");
        } else {
            System.out.println("The media is not found in the cart.");
        }
    }
    public float totalCost() {
        float sum = 0.0f;

        for (Media media : itemsOrdered) {
            sum += media.getCost();
        }

        return sum;
    }
    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }
    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }
    public Media searchByTitle(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }
    public Media searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }
    public int getNumberOfDVDs() {
        int count = 0;

        for (Media media : itemsOrdered) {
            if (media instanceof DigitalVideoDisc) {
                count++;
            }
        }
        return count;
    }
    public void emptyCart() {
        itemsOrdered.clear();
    }
    public boolean isEmpty() {
        return itemsOrdered.isEmpty();
    }
    public void print() {
        if (itemsOrdered.isEmpty()) {
            System.out.println("The cart is empty.");
            return;
        }
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println(i + ". " + itemsOrdered.get(i));
        }
        System.out.println("Total cost: " + totalCost());
    }
}
