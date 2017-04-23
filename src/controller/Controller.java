package controller;

import java.util.concurrent.Semaphore;

/**
 * Interface for a specific Controller, extends {@link SurrogateController}.
 * Exposes also the methods usable by the threads.
 * 
 */
public interface Controller extends SurrogateController {

    /**
     * Return a semaphore used for the synchronization of threads. 
     * @return the semaphore.
     */
    Semaphore getSemaphore();

    /**
     * Starts the initial deployment phase for all player by starting {@link StatesArmer} thread.
     */
    void startInitialDeploymentPhase();

    /**
     * Starts the battle phase for a single player by starting {@link BattleManager} thread.
     */
    void startBattlePhase();

}
