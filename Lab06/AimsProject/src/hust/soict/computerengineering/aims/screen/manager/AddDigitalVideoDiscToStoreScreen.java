package hust.soict.computerengineering.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store, "Add DVD");
    }

    @Override
    protected void addSpecificFields(JPanel panel) {
        tfDirector = new JTextField();
        tfLength = new JTextField();
        panel.add(new JLabel("Director:"));
        panel.add(tfDirector);
        panel.add(new JLabel("Length:"));
        panel.add(tfLength);
    }

    @Override
    protected void handleAddItem() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());
        DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, cost);
        store.addMedia(dvd);
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
        tfDirector.setText("");
        tfLength.setText("");
    }
}