package controller;

/**
 * The responsible to manage the game state. It records the actual {@link Status} of the game
 * and allows the user to read or modify that. 
 */
public interface StatusManager {

    /**
     * Gets the actual game status.
     * @return the actual game status.
     */
    Status getGameStatus();

    /**
     * Sets the game status.
     * @param status
     *              the status to be add.
     */
    void setGameStatus(Status status);

}
