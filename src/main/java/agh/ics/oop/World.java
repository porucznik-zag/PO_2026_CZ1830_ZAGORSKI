package agh.ics.oop;

import agh.ics.oop.model.*;
import agh.ics.oop.model.maps.AbstractWorldMap;
import agh.ics.oop.model.maps.GrassField;
import agh.ics.oop.model.maps.RectangularMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {
    static void main(String[] args) {
        try {
            List<MoveDirection> animalDirections = OptionsParser.parse(args);
            MapChangeListener consoleMapDisplay = new ConsoleMapDisplay();
            List<Vector2d> animalPositions = List.of(new Vector2d(2,2), new Vector2d(3,4));

            List<Simulation> simulations = new ArrayList<>();
            Random random = new Random();

            for (int i = 0; i < 4000; i++) {
                AbstractWorldMap map = random.nextBoolean() ? new RectangularMap() : new GrassField(10);
                map.addObserver(consoleMapDisplay);
                simulations.add(new Simulation(animalPositions, animalDirections, map));
            }

            SimulationEngine engine = new SimulationEngine(simulations);
//            engine.runAsync();
            engine.runAsyncInThreadPool();
            engine.awaitSimulationsEnd();

        } catch (UnsupportedParameterException | InterruptedException e) {
            IO.println(e.getMessage());
        }

        IO.println("System stopped working.");
    }
}
