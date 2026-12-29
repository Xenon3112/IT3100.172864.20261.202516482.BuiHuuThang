package hust.soict.computerengineering.aims.screen.customer.controller;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;
import hust.soict.computerengineering.aims.store.Store;
import hust.soict.computerengineering.aims.exception.PlayerException;

import javafx.beans.binding.Bindings;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Locale;

public class CartController {
    private final Store store;
    private final Cart cart;
    private FilteredList<Media> filteredItems;

    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media, Integer> colMediaId;
    @FXML private TableColumn<Media, String> colMediaTitle;
    @FXML private TableColumn<Media, String> colMediaCategory;
    @FXML private TableColumn<Media, Float> colMediaCost;

    @FXML private Button btnPlay;
    @FXML private Button btnRemove;
    @FXML private Label costLabel;
    @FXML private TextField tfFilter;
    @FXML private RadioButton radioBtnFilterId;
    @FXML private RadioButton radioBtnFilterTitle;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    private void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<>("cost"));

        filteredItems = new FilteredList<>(cart.getItemsOrdered());
        SortedList<Media> sortedItems = new SortedList<>(filteredItems);
        sortedItems.comparatorProperty().bind(tblMedia.comparatorProperty());
        tblMedia.setItems(sortedItems);

        updateButtonBar(null);
        tblMedia.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldMedia, newMedia) -> updateButtonBar(newMedia));

        tfFilter.textProperty().addListener(
                (obs, oldText, newText) -> showFilteredMedia(newText));
        radioBtnFilterId.selectedProperty().addListener(
                (obs, oldValue, selected) -> {
                    if (selected) showFilteredMedia(tfFilter.getText());
                });
        radioBtnFilterTitle.selectedProperty().addListener(
                (obs, oldValue, selected) -> {
                    if (selected) showFilteredMedia(tfFilter.getText());
                });
        showFilteredMedia(tfFilter.getText());

        costLabel.textProperty().bind(Bindings.createStringBinding(
                () -> String.format(Locale.US, "%.2f $", cart.totalCost()),
                cart.getItemsOrdered()));
    }

    private void updateButtonBar(Media media) {
        btnRemove.setVisible(media != null);
        btnPlay.setVisible(media instanceof Playable);
    }

    private void showFilteredMedia(String text) {
        String keyword = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
        boolean byId = radioBtnFilterId.isSelected();
        tblMedia.getSelectionModel().clearSelection();
        filteredItems.setPredicate(media -> matches(media, keyword, byId));
    }

    private static boolean matches(Media media, String keyword, boolean byId) {
        if (keyword.isEmpty()) return true;
        if (byId) return Integer.toString(media.getId()).equals(keyword);
        String title = media.getTitle();
        return title != null && title.toLowerCase(Locale.ROOT).contains(keyword);
    }

    @FXML
    private void btnRemovePressed() {
        Media selected = tblMedia.getSelectionModel().getSelectedItem();
        if (selected != null) {
            cart.removeMedia(selected);
            tblMedia.getSelectionModel().clearSelection();
        }
    }

    @FXML
    private void btnPlayPressed() {
        Media selected = tblMedia.getSelectionModel()
                .getSelectedItem();

        if (selected instanceof Playable playable) {
            try {
                playable.play();
            } catch (PlayerException e) {
                new Alert(Alert.AlertType.ERROR,
                        e.getMessage()).showAndWait();
            }
        }
    }

    @FXML
    private void btnPlaceOrderPressed() {
        if (cart.isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Your cart is empty.").showAndWait();
            return;
        }
        String message = "Order all " + cart.getItemsOrdered().size()
                + " items for " + costLabel.getText() + "?";
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, message,
                ButtonType.OK, ButtonType.CANCEL);
        confirm.setHeaderText("Place Order");
        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            cart.emptyCart();
            tfFilter.clear();
            new Alert(Alert.AlertType.INFORMATION, "Order placed.").showAndWait();
        }
    }

    public static void open(ActionEvent event, Store store, Cart cart) {
        switchScreen(event, "Cart", new CartController(store, cart));
    }

    @FXML
    private void btnViewStorePressed(ActionEvent event) {
        switchScreen(event, "Store", new ViewStoreController(store, cart));
    }

    private static void switchScreen(ActionEvent event, String name, Object controller) {
        String path = "/hust/soict/computerengineering/aims/screen/customer/view/"
                + name + ".fxml";
        try {
            URL url = CartController.class.getResource(path);
            if (url == null) throw new IOException("Missing FXML: " + path);
            FXMLLoader loader = new FXMLLoader(url);
            loader.setController(controller);
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(name);
        } catch (IOException ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Cannot open " + name
                    + ". Check the Run console for details.").showAndWait();
        }
    }
}

