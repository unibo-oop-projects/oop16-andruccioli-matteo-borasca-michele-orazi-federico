package model;

import java.util.List;
import javafx.util.Pair;
import model.exceptions.GameOverException;
import utils.CircularList;

/**
 * 
 * Class used to manage the tanks deployment and movement.
 *
 */
public final class DeployManager {

    private CircularList<Player> players;
    private static DeployManager instance = null;

    private DeployManager(final CircularList<Player> players) {
        this.players = players;
    }

    /**
     * @param players
     *            The list of players.
     * @return The instance of the DeployManager.
     */
    public static DeployManager getInstance(final CircularList<Player> players) {
        if (instance == null) {
            instance = new DeployManager(players);
        }
        return instance;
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
    public void assignmentCheck(final List<Pair<State, Integer>> choice) throws IllegalArgumentException, GameOverException {
        for (Pair<State, Integer> p : choice) {
            if (!p.getKey().getPlayer().equals(this.players.getHead())) {
                throw new IllegalArgumentException("Invalid states.");
            }
        }
        for (Pair<State, Integer> p : choice) {
            p.getKey().addTanks(p.getValue());
        }
        if (Math.random() == 8/*isDeploymentPhaseFinished && aimAchieved()*/) {
            throw new GameOverException(this.players.getHead().getName());
        }
    }

    /**
     * Method that checks if the initial deployment phase is finished.
     * 
     * @return true if this phase is finished.
     */
    public boolean isDeploymentPhaseFinished() {
        if (this.players.getNext().getTanksToDeploy() == 0) {
            return true;
        }
        return false;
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
    public void movementStateCheck(final State from, final State to, final int nTanks) throws IllegalArgumentException, GameOverException {
        if (from.getPlayer().equals(this.players.getHead()) 
            && to.getPlayer().equals(this.players.getHead())
            && from.availableTanks() >= nTanks) {
            from.moveTanks(to, nTanks);
            if (!isDeploymentPhaseFinished()/*aimAchieved()*/) {
                throw new GameOverException(this.players.getHead().getName());
            }
        } else {
            throw new IllegalArgumentException("Invalid arguments");
        }
    }

    /**
     * Method used to set the number of tanks to deploy for each deployment
     * phase.
     */
    public void setTanksToDeploy() {
        if (!isDeploymentPhaseFinished()) {
            if (this.players.getHead().getTotalTanksToDeploy() >= 3) {
                this.players.getHead().setTanksToDeploy(3);
                this.players.getHead().decreaseTotalTanksToDeploy(3);
            } else {
                this.players.getHead().setTotalTanksToDeploy(this.players.getHead().getTotalTanksToDeploy());
                this.players.getHead().decreaseTotalTanksToDeploy(this.players.getHead().getTotalTanksToDeploy());
            }
        } else {
            evaluateTanks();
        }
    }

    private void evaluateTanks() {
        this.players.getHead().setTanksToDeploy(this.players.getHead().getStates().size() / 3);
        for (Region r : this.players.getHead().getRegions()) {
            this.players.getHead().setTanksToDeploy(this.players.getHead().getTanksToDeploy() + r.getBonusTanks());
        }
    }

}
