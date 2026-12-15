package agh.ics.oop.presenter;

import agh.ics.oop.SimulationApp;
import agh.ics.oop.model.*;
import agh.ics.oop.model.elements.WorldElement;
import agh.ics.oop.model.maps.AbstractWorldMap;
import agh.ics.oop.model.maps.WorldMap;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;


public class SimulationPresenter implements MapChangeListener {
    private static final int FIELD_WIDTH = 40;
    private static final int FIELD_HEIGHT = 40;

    @FXML
    private GridPane mapGrid;

    @FXML
    private Label infoLabel;

    private AbstractWorldMap worldMap;
    private SimulationApp app;

    public void setApp(SimulationApp app) {
        this.app = app;
    }

    public void setWorldMap(AbstractWorldMap worldMap) {
        this.worldMap = worldMap;
        drawMap();
    }

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        Platform.runLater(() -> {
            drawMap();
            infoLabel.setText(message);
        });
    }

    public void drawMap() {
        clearGrid();

        Boundary bounds = worldMap.getCurrentBounds();
        int minX = bounds.lowerLeft().getX();
        int maxX = bounds.upperRight().getX();
        int minY = bounds.lowerLeft().getY();
        int maxY = bounds.upperRight().getY();

        int columnsCount = maxX - minX + 2;
        int rowsCount = maxY - minY + 2;

        for (int i = 0; i < columnsCount; i++) {
            mapGrid.getColumnConstraints().add(new ColumnConstraints(FIELD_WIDTH));
        }
        for (int i = 0; i < rowsCount; i++) {
            mapGrid.getRowConstraints().add(new RowConstraints(FIELD_HEIGHT));
        }

        addLabelToGrid("y\\x", 0, 0);

        for (int x = minX; x <= maxX; x++) {
            addLabelToGrid(String.valueOf(x), x - minX + 1, 0);
        }

        for (int y = minY; y <= maxY; y++) {
            addLabelToGrid(String.valueOf(y), 0, maxY - y + 1);
        }

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                Vector2d position = new Vector2d(x, y);
                WorldElement element = worldMap.objectAt(position);
                if (element != null) {
                    addLabelToGrid(element.toString(), x - minX + 1, maxY - y + 1);
                }
            }
        }
    }

    private void addLabelToGrid(String text, int column, int row) {
        Label label = new Label(text);
        GridPane.setHalignment(label, HPos.CENTER);
        mapGrid.add(label, column, row);
    }

    private void clearGrid() {
        mapGrid.getChildren().retainAll(mapGrid.getChildren().getFirst());
        mapGrid.getColumnConstraints().clear();
        mapGrid.getRowConstraints().clear();
    }

    @FXML
    private void onBackClicked() {
        try {
            app.showHomeScene();
        } catch (Exception e) {
            infoLabel.setText("Nie udało się wrócić do ekranu konfiguracyjnego.");
        }
    }
}