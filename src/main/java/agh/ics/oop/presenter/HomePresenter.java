package agh.ics.oop.presenter;

import agh.ics.oop.OptionsParser;
import agh.ics.oop.SimulationApp;
import agh.ics.oop.model.*;
import agh.ics.oop.model.maps.AbstractWorldMap;
import agh.ics.oop.model.maps.GrassField;
import agh.ics.oop.model.maps.RectangularMap;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.List;
import java.util.Objects;

public class HomePresenter {
    private static final String RECTANGULAR_MAP = "Mapa prostokątna";
    private static final String GRASS_FIELD = "Pole z trawą";

    @FXML
    private TextField movesTextField;

    @FXML
    private ComboBox<String> mapTypeComboBox;

    @FXML
    private Label infoLabel;

    private SimulationApp app;

    public void setApp(SimulationApp app) {
        this.app = app;
    }

    @FXML
    private void initialize() {
        mapTypeComboBox.getItems().addAll(RECTANGULAR_MAP, GRASS_FIELD);
        mapTypeComboBox.setValue(GRASS_FIELD);
    }

    @FXML
    private void onStartClicked() {
        infoLabel.setText("");

        String text = movesTextField.getText().trim();
        String[] args = text.isEmpty() ? new String[0] : text.split("\\s+");

        try {
            List<MoveDirection> directions = OptionsParser.parse(args);
            List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
            AbstractWorldMap map = Objects.equals(mapTypeComboBox.getValue(), RECTANGULAR_MAP) ? new RectangularMap() : new GrassField(10);

            app.showSimulationScene(map, positions, directions);
        } catch (UnsupportedParameterException e) {
            infoLabel.setText("Błąd podczas parsowania: " + e.getMessage());
        } catch (Exception e) {
            infoLabel.setText("Nie udało się uruchomić symulacji.");
        }
    }
}