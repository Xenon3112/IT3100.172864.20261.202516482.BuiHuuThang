package hust.soict.computerengineering.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfId;
    private JTextField tfAuthors;

    public AddBookToStoreScreen(Store store) {
        super(store, "Add Book");
    }

    @Override
    protected void addSpecificFields(JPanel panel) {
        tfId = new JTextField();
        tfAuthors = new JTextField();
        panel.add(new JLabel("ID:"));
        panel.add(tfId);
        panel.add(new JLabel("Authors:"));
        panel.add(tfAuthors);
    }

    @Override
    protected void handleAddItem() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());
        int id = Integer.parseInt(tfId.getText());
        Book book = new Book(id, title, category, cost);
        for (String author : tfAuthors.getText().split(",")) {
            book.addAuthor(author.trim());
        }
        store.addMedia(book);
        tfId.setText("");
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
        tfAuthors.setText("");
    }
}