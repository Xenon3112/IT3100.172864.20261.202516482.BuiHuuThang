package hust.soict.computerengineering.aims;

import java.util.Scanner;
import javax.swing.JOptionPane;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.store.Store;

import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.Track;
import hust.soict.computerengineering.aims.media.Playable;

import hust.soict.computerengineering.aims.exception.LimitExceededException;
import hust.soict.computerengineering.aims.exception.PlayerException;

public class Aims {
    private static Scanner scanner = new Scanner(System.in);
    private static Store store = new Store();
    private static Cart cart = new Cart();
    public static void main(String[] args) {
        initializeStore();
        int choice;
        do {
            showMenu();
            choice = readInt("Your choice: ");
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    viewCart();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        scanner.close();
    }
    public static void initializeStore() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation", 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", 24.95f);
        Book book = new Book(
                10, "Java Programming", "Computer", 50.0f);
        book.addAuthor("Nguyen Van A");
        CompactDisc cd = new CompactDisc(
                20, "Music Album", "Music", 30.0f,
                "Director A", "Artist A");
        cd.addTrack(new Track("Song 1", 180));
        cd.addTrack(new Track("Song 2", 200));
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book);
        store.addMedia(cd);
    }
    public static void showMenu() {
        System.out.println("\n========== AIMS ==========");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("==========================");
    }
    public static void storeMenu() {
        System.out.println("\n========== STORE MENU ==========");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("================================");
    }
    public static void mediaDetailsMenu() {
        System.out.println("\n========== MEDIA DETAILS ==========");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("===================================");
    }
    public static void cartMenu() {
        System.out.println("\n========== CART MENU ==========");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("===============================");
    }
    public static void viewStore() {
        int choice;
        do {
            System.out.println("\n========== STORE ==========");
            store.printStore();
            storeMenu();
            choice = readInt("Your choice: ");
            switch (choice) {
                case 1:
                    seeMediaDetails();
                    break;
                case 2:
                    addMediaToCart();
                    break;
                case 3:
                    playMediaInStore();
                    break;
                case 4:
                    viewCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
    public static void seeMediaDetails() {
        String title = readLine("Enter media title: ");
        Media media = store.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found!");
            return;
        }
        System.out.println("\n" + media);
        int choice;
        do {
            mediaDetailsMenu();
            choice = readInt("Your choice: ");
            switch (choice) {
                case 1:
                    try {
                        cart.addMedia(media);
                    } catch (LimitExceededException e) {
                        System.err.println(e.getMessage());
                    }
                    if (media instanceof DigitalVideoDisc) {
                        System.out.println("Number of DVDs in cart: "
                                + cart.getNumberOfDVDs());
                    }
                    break;
                case 2:
                    playMedia(media);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
    public static void addMediaToCart() {
        String title = readLine("Enter media title: ");
        Media media = store.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found!");
            return;
        }
        try {
            cart.addMedia(media);
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
        }
        if (media instanceof DigitalVideoDisc) {
            System.out.println("Number of DVDs in cart: "
                    + cart.getNumberOfDVDs());
        }
    }
    public static void playMediaInStore() {
        String title = readLine("Enter media title: ");
        Media media = store.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found!");
            return;
        }
        playMedia(media);
    }
    public static void playMedia(Media media) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();

            } catch (PlayerException e) {
                System.err.println(e.getMessage());
                System.err.println(e.toString());
                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Player Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        } else {
            System.out.println("This media cannot be played!");
        }
    }
    public static void updateStore() {
        int choice;
        do {
            System.out.println("\n========== UPDATE STORE ==========");
            System.out.println("1. Add media to store");
            System.out.println("2. Remove media from store");
            System.out.println("0. Back");
            System.out.println("==================================");
            choice = readInt("Your choice: ");
            switch (choice) {
                case 1:
                    try {
                        createMedia();
                    } catch (IllegalArgumentException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 2:
                    removeMediaFromStore();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
    public static void createMedia() {
        System.out.println("\nChoose media type:");
        System.out.println("1. Book");
        System.out.println("2. DVD");
        System.out.println("3. CD");
        int type = readInt("Your choice: ");
        String title = readLine("Title: ");
        String category = readLine("Category: ");
        float cost = readFloat("Cost: ");
        Media media = null;
        switch (type) {
            case 1: {
                int id = readInt("ID: ");
                Book book = new Book(id, title, category, cost);
                int numberOfAuthors = readInt("Number of authors: ");
                for (int i = 0; i < numberOfAuthors; i++) {
                    String author = readLine("Author " + (i + 1) + ": ");
                    book.addAuthor(author);
                }
                media = book;
                break;
            }
            case 2: {
                String director = readLine("Director: ");
                media = new DigitalVideoDisc(
                        title, category, director, cost);
                break;
            }
            case 3: {
                int id = readInt("ID: ");
                String director = readLine("Director: ");
                String artist = readLine("Artist: ");
                CompactDisc cd = new CompactDisc(
                        id, title, category, cost, director, artist);
                int numberOfTracks = readInt("Number of tracks: ");
                for (int i = 0; i < numberOfTracks; i++) {
                    String trackTitle = readLine(
                            "Track " + (i + 1) + " title: ");
                    int length = readInt(
                            "Track " + (i + 1) + " length: ");
                    cd.addTrack(new Track(trackTitle, length));
                }
                media = cd;
                break;
            }
            default:
                System.out.println("Invalid media type!");
                return;
        }
        store.addMedia(media);
    }
    public static void removeMediaFromStore() {
        String title = readLine("Enter media title: ");
        Media media = store.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found!");
            return;
        }
        store.removeMedia(media);
    }
    public static void viewCart() {
        int choice;
        do {
            System.out.println("\n========== CURRENT CART ==========");
            cart.print();
            cartMenu();
            choice = readInt("Your choice: ");
            switch (choice) {
                case 1:
                    filterCart();
                    break;
                case 2:
                    sortCart();
                    break;
                case 3:
                    removeMediaFromCart();
                    break;
                case 4:
                    playMediaInCart();
                    break;
                case 5:
                    placeOrder();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
    public static void filterCart() {
        System.out.println("\n1. Filter by ID");
        System.out.println("2. Filter by title");
        int choice = readInt("Your choice: ");
        Media media = null;
        if (choice == 1) {
            int id = readInt("Enter media ID: ");
            media = cart.searchById(id);
        } else if (choice == 2) {
            String title = readLine("Enter media title: ");
            media = cart.searchByTitle(title);
        } else {
            System.out.println("Invalid choice!");
            return;
        }
        if (media == null) {
            System.out.println("Media not found in cart!");
        } else {
            System.out.println(media);
        }
    }
    public static void sortCart() {
        System.out.println("\n1. Sort by title");
        System.out.println("2. Sort by cost");
        int choice = readInt("Your choice: ");
        switch (choice) {
            case 1:
                cart.sortByTitleCost();
                System.out.println("Cart sorted by title.");
                cart.print();
                break;
            case 2:
                cart.sortByCostTitle();
                System.out.println("Cart sorted by cost.");
                cart.print();
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    public static void removeMediaFromCart() {
        String title = readLine("Enter media title: ");
        Media media = cart.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found in cart!");
            return;
        }
        cart.removeMedia(media);
    }
    public static void playMediaInCart() {
        String title = readLine("Enter media title: ");
        Media media = cart.searchByTitle(title);
        if (media == null) {
            System.out.println("Media not found in cart!");
            return;
        }
        playMedia(media);
    }
    public static void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        System.out.println("An order has been created successfully!");
        System.out.println("Total cost: " + cart.totalCost());
        cart.emptyCart();
        System.out.println("Your cart is now empty.");
    }
    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }
    public static float readFloat(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Float.parseFloat(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
    public static String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}
