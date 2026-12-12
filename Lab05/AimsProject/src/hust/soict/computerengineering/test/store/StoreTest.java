package hust.soict.computerengineering.test.store;

import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", 24.95f);
        System.out.println("===== ADD MEDIA =====");
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        System.out.println("\n===== STORE AFTER ADDING =====");
        store.printStore();
        System.out.println("\n===== REMOVE MEDIA =====");
        store.removeMedia(dvd1);
        System.out.println("\n===== STORE AFTER REMOVING =====");
        store.printStore();
    }
}
