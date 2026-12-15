package agh.ics.oop;

import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.maps.AbstractWorldMap;
import agh.ics.oop.presenter.HomePresenter;
import agh.ics.oop.presenter.SimulationPresenter;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;

public class SimulationApp extends Application {
    private Stage primaryStage;
    private SimulationEngine engine;

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("SimulationApp");

        showHomeScene();
        this.primaryStage.show();
    }

    public void showHomeScene() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/home.fxml"));
        BorderPane root = loader.load();

        HomePresenter presenter = loader.getController();
        presenter.setApp(this);

        primaryStage.setScene(new Scene(root));
    }

    public void showSimulationScene(AbstractWorldMap map, List<Vector2d> positions, List<MoveDirection> directions) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/simulation.fxml"));
        BorderPane root = loader.load();

        SimulationPresenter presenter = loader.getController();
        presenter.setApp(this);
        presenter.setWorldMap(map);
        map.addObserver(presenter);

        Simulation simulation = new Simulation(positions, directions, map);
        engine = new SimulationEngine(List.of(simulation));
        engine.runAsync();

        primaryStage.setScene(new Scene(root));
    }

    @Override
    public void stop() throws Exception {
        if (engine != null) {
            engine.awaitSimulationsEnd();
        }
        super.stop();
    }
}
