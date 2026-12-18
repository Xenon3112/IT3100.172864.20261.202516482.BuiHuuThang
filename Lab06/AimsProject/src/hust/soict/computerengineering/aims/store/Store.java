package hust.soict.computerengineering.aims.store;

import java.util.ArrayList;
import hust.soict.computerengineering.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();
    public void addMedia(Media media) {
        if (media == null) {
            return;
        }
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("The media has been added to the store.");
        } else {
            System.out.println("The media already exists in the store.");
        }
    }
    public void removeMedia(Media media) {
        if (itemsInStore.remove(media)) {
            System.out.println("The media has been removed from the store.");
        } else {
            System.out.println("The media is not found in the store.");
        }
    }
    public Media searchByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }
    public Media searchById(int id) {
        for (Media media : itemsInStore) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }
    public ArrayList<Media> getItemsInStore() {
        return new ArrayList<Media>(itemsInStore);
    }
    public void printStore() {
        if (itemsInStore.isEmpty()) {
            System.out.println("The store is empty.");
            return;
        }
        for (Media media : itemsInStore) {
            System.out.println(media);
        }
    }
}
