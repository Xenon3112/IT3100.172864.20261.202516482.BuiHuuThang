package hust.soict.computerengineering.javafx;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.control.RadioButton;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class PainterController {

    @FXML
    private Pane drawingArea;

    @FXML
    private RadioButton pen;

    @FXML
    private RadioButton eraser;

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        Circle newCircle = new Circle(
                event.getX(), event.getY(), 4);

        if (eraser.isSelected()) {
            newCircle.setFill(Color.WHITE);
        } else {
            newCircle.setFill(Color.BLACK);
        }

        drawingArea.getChildren().add(newCircle);
    }

    @FXML
    private void initialize() {
        Rectangle clip = new Rectangle();

        clip.widthProperty().bind(drawingArea.widthProperty());
        clip.heightProperty().bind(drawingArea.heightProperty());

        drawingArea.setClip(clip);
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingArea.getChildren().clear();
    }
}