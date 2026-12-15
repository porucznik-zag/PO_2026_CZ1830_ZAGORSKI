package agh.ics.oop;

import agh.ics.oop.model.*;
import agh.ics.oop.model.elements.Animal;
import agh.ics.oop.model.maps.RectangularMap;
import agh.ics.oop.model.maps.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class Simulation implements Runnable {
    private final List<Animal> animals;
    private final List<MoveDirection> animalsMoves;
    private final WorldMap map;


    public Simulation(List<Vector2d> animalsPositions, List<MoveDirection> animalsMoves, WorldMap map) {
        this.animals = new ArrayList<>();
        this.animalsMoves = animalsMoves;
        this.map = map;

        for (Vector2d position: animalsPositions) {
            Animal animal = new Animal(position);
            try {
                this.map.place(animal);
                this.animals.add(animal);
            } catch (IllegalArgumentException e) {
                IO.println(e.getMessage());
            }
        }
    }

    public Simulation() {
        this(new ArrayList<>(), new ArrayList<>(), new RectangularMap());
    }

    public List<Animal> getAnimals() {
        return this.animals;
    }

    @Override
    public void run() {
        int numberOfAnimals = animals.size();
        int currentMoveIndex = 0;

        if (numberOfAnimals == 0) {
            return;
        }

        for (MoveDirection direction: animalsMoves) {
            // opóźnienie czasowa dla lepszego efektu UI/UX
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            int currentAnimalIndex = currentMoveIndex % numberOfAnimals;
            Animal currentAnimal = animals.get(currentAnimalIndex);

            map.move(currentAnimal, direction);

            currentMoveIndex++;
        }
    }
}
