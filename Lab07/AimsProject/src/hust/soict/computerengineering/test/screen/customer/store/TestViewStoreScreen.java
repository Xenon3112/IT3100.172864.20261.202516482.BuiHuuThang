package hust.soict.computerengineering.test.screen.customer.store;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.media.*;
import hust.soict.computerengineering.aims.store.Store;
import hust.soict.computerengineering.aims.screen.customer.controller.ViewStoreController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {

    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {

        final String STORE_FXML_FILE_PATH =
                "/hust/soict/computerengineering/aims/screen/customer/view/Store.fxml";

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(STORE_FXML_FILE_PATH));

        ViewStoreController viewStoreController =
                new ViewStoreController(store, cart);

        fxmlLoader.setController(viewStoreController);

        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {

        store = new Store();
        cart = new Cart();

        // Tao DVD
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation",
                "Roger Allers", 87, 19.95f);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction",
                "George Lucas", 124, 24.95f);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
                "Aladdin", "Animation",
                "John Musker", 90, 18.99f);

        // Tao Book
        Book book1 = new Book(
                4, "Clean Code", "Programming", 30.5f);

        Book book2 = new Book(
                5, "Effective Java", "Programming", 45.5f);

        // Tao CD
        CompactDisc cd1 = new CompactDisc(
                6, "Music Album", "Music",
                15.99f, "Director A", "Artist A");

        cd1.addTrack(new Track("Track 01", 200));
        cd1.addTrack(new Track("Track 02", 180));

        // Them san pham vao cua hang
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(book1);
        store.addMedia(book2);
        store.addMedia(cd1);

        launch(args);
    }
}