package hust.soict.computerengineering.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfId;
    private JTextField tfDirector;
    private JTextField tfArtist;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store, "Add CD");
    }

    @Override
    protected void addSpecificFields(JPanel panel) {
        tfId = new JTextField();
        tfDirector = new JTextField();
        tfArtist = new JTextField();
        panel.add(new JLabel("ID:"));
        panel.add(tfId);
        panel.add(new JLabel("Director:"));
        panel.add(tfDirector);
        panel.add(new JLabel("Artist:"));
        panel.add(tfArtist);
    }

    @Override
    protected void handleAddItem() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());
        int id = Integer.parseInt(tfId.getText());
        CompactDisc cd = new CompactDisc(
                id, title, category, cost, tfDirector.getText(), tfArtist.getText());
        store.addMedia(cd);
        tfId.setText("");
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
        tfDirector.setText("");
        tfArtist.setText("");
    }
}