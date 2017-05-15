package model;

import java.util.List;
import javafx.util.Pair;
import model.exceptions.GameOverException;
import model.player.Player;
import model.region.Region;
import model.state.State;
import utils.CircularList;
import utils.Log;

/**
 * 
 * Class used to manage the tanks deployment and movement.
 *
 */
public final class DeployManager {

    private static final String NOT_INITIALIZED_ERROR_MESSAGE = "DeployManager not initialized.";
    private CircularList<Player> players;
    private boolean initialized;

    private static class DeployManagerHolder {
        private static final DeployManager SINGLETON = new DeployManager();
    }

    private DeployManager() {
        this.initialized = false;
    }

    /**
     * @return The instance of the DeployManager.
     */
    public static DeployManager getInstance() {
        return DeployManagerHolder.SINGLETON;
    }

    /**
     * Method to initialize the DeployManager.
     * 
     * @param players
     *            The list of the players.
     */
    public void init(final CircularList<Player> players) {
        if (!this.initialized) {
            this.players = players;
            this.initialized = true;
        }
    }

    /**
     * Method that checks if a combination of State and nTanks is valid for that
     * player, if it's valid the assignment is committed.
     * 
     * @param choice
     *            The combinations of State Integer the player made.
     * @throws IllegalArgumentException
     *          if 1 or more States don't belong to the actualPlayer.
     * @throws GameOverException
     *          if the player has won the game.
     */
    public void assignmentCheck(final List<Pair<State, Integer>> choice)
            throws IllegalArgumentException, GameOverException {
        if (!this.initialized) {
            throw new IllegalStateException(NOT_INITIALIZED_ERROR_MESSAGE);
        }
        for (final Pair<State, Integer> p : choice) {
            if (!p.getKey().getPlayer().equals(this.players.getHead())) {
                throw new IllegalArgumentException("Invalid states.");
            }
        }
        String temp = this.players.getHead().getName() + " added: ";
        for (final Pair<State, Integer> p : choice) {
            p.getKey().addTanks(p.getValue());
            temp += p.getValue() + " tanks in " + p.getKey().getName() + ", ";
        }
        Log.getLog().send(temp);
        this.players.getHead().resetTanksToDeploy();
        if (AimManager.getInstance().checkWin()) {
            throw new GameOverException(this.players.getHead().getName());
        }
    }

    /**
     * Method that checks if the initial deployment phase is finished.
     * 
     * @return true if this phase is finished.
     */
    public boolean isDeploymentPhaseFinished() {
        if (!this.initialized) {
            throw new IllegalStateException(NOT_INITIALIZED_ERROR_MESSAGE);
        }
        return this.players.getHead().getTotalTanksToDeploy() == 0 && this.players.getHead().getTanksToDeploy() == 0;
    }

    /**
     * Method that checks if a movement from a state to another is valid, in
     * case it is the movement is committed.
     * 
     * @param from
     *            The state from where the tanks are moved.
     * @param to
     *            The state to where the tanks need to be moved.
     * @param nTanks
     *            The amount of tanks to move.
     * @throws IllegalArgumentException
     *          If some of the arguments are wrong.
     *          @throws GameOverException
     *          if the player has won the game.
     */
    public void movementStateCheck(final State from, final State to, final int nTanks)
            throws IllegalArgumentException, GameOverException {
        if (!this.initialized) {
            throw new IllegalStateException(NOT_INITIALIZED_ERROR_MESSAGE);
        }
        if (from.getPlayer().equals(this.players.getHead()) 
            && to.getPlayer().equals(this.players.getHead())
            && from.availableTanks() >= nTanks) {
            from.moveTanks(to, nTanks);
            if (AimManager.getInstance().checkWin()) {
                throw new GameOverException(this.players.getHead().getName());
            }
        } else {
            throw new IllegalArgumentException("Invalid arguments");
        }
        Log.getLog().send(this.players.getHead().getName() + " has moved " + nTanks 
                          + " tanks from " + from.getName() + " to " + to.getName() + ".");
    }

    /**
     * Method used to set the number of tanks to deploy for each deployment
     * phase.
     */
    public void setTanksToDeploy() {
        if (!this.initialized) {
            throw new IllegalStateException(NOT_INITIALIZED_ERROR_MESSAGE);
        }
        if (!isDeploymentPhaseFinished()) {
            if (this.players.getHead().getTotalTanksToDeploy() >= 3) {
                this.players.getHead().addTanksToDeploy(3);
                this.players.getHead().decreaseTotalTanksToDeploy(3);
            } else {
                this.players.getHead().addTanksToDeploy(this.players.getHead().getTotalTanksToDeploy());
                this.players.getHead().decreaseTotalTanksToDeploy(this.players.getHead().getTotalTanksToDeploy());
            }
        } else {
            evaluateTanks();
        }
        Log.getLog().send(this.players.getHead().getName() + " has " + this.players.getHead().getTanksToDeploy() 
                          + " tanks to deploy this turn.");
    }

    /**
     * Method used to reset the Singleton when exit a game.
     */
    public void clear() {
        this.players = null;
        this.initialized = false;
    }

    private void evaluateTanks() {
        this.players.getHead().addTanksToDeploy(this.players.getHead().getStates().size() / 3);
        for (final Region r : this.players.getHead().getRegions()) {
            this.players.getHead().addTanksToDeploy(this.players.getHead().getTanksToDeploy() + r.getBonusTanks());
        }
    }

}
