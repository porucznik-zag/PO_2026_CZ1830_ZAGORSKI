package agh.ics.oop.model;

import agh.ics.oop.model.maps.WorldMap;

public class ConsoleMapDisplay implements MapChangeListener {
    private int amountsOfUpdates = 0;

    @Override
    public synchronized void mapChanged(WorldMap worldMap, String message) {
        amountsOfUpdates++;

        IO.println("\n" + "Map ID: %s".formatted(worldMap.getId()));
        IO.println(message);
        IO.println("Total updates so far: " + amountsOfUpdates);
        IO.println(worldMap);
    }

    // * Adnotacja:
    // Dzięki dodaniu synchronized asynchroniczne wypisywanie w konsoli nie będzie sobie nawzajem przeszkadzać
    // (nie będzie pomieszanych linijek visualizera).
}
