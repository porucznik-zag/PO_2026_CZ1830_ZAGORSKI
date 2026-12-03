package agh.ics.oop;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimulationEngine {
    private static final int DEFAULT_NUMBER_OF_THREADS_IN_POOL = 4;
    private final List<Simulation> simulations;
    private final List<Thread> threads;
    private ExecutorService executorService;

    public SimulationEngine(List<Simulation> simulations) {
        this.simulations = simulations;
        this.threads = new ArrayList<>();
    }

    public SimulationEngine() {
        this(new ArrayList<>());
    }

    public void runSync() {
        for (Simulation simulation : simulations) {
            simulation.run();
        }
    }

    // Obsługuje listę wątków (A)
    public void runAsync() {
        threads.clear();

        for (Simulation simulation : simulations) {
            Thread thread = new Thread(simulation);
            threads.add(thread);
            thread.start();
        }
    }

    // Obsługuje pulę wątków (B)
    public void runAsyncInThreadPool() {
        executorService = Executors.newFixedThreadPool(DEFAULT_NUMBER_OF_THREADS_IN_POOL);
        for (Simulation simulation : simulations) {
            executorService.submit(simulation);
        }
    }

    public void awaitSimulationsEnd() throws InterruptedException {
        // (A) Lista wątków
        for (Thread thread : threads) {
            thread.join();
        }
        threads.clear();

        // (B) Pula wątków (Executor)
        if (executorService != null) {
            executorService.shutdown(); // zamknięcie kolejki wątków (to co jest ma się dokończyć)
            if (!executorService.awaitTermination(10, TimeUnit.SECONDS)) { // jeśli przekroczy 10 sekund
                executorService.shutdownNow(); // usunięcie z kolejki wszystkiego i przerwanie działających wątków
            }
        }
        executorService = null;
    }
}
