package controller;

import java.util.List;
import utils.Pair;
import model.Model;
import model.State;
import view.View;

/**
 * Implementation of {@link Controller} interface by using singleton pattern.
 */
public final class ControllerImpl implements Controller {

    private Model model;
    private View view;
    private StatusManager statusMgr;

    private static Controller SINGLETON = null;

    private ControllerImpl() {
        this.statusMgr = StatusManagerImpl.getStatusManager();
    }

    /**
     * Getter of the object as required in singleton pattern.
     * @return the singleton object.
     */
    public static Controller getController() {
        if (SINGLETON == null) {
            SINGLETON = new ControllerImpl();
        }
        return SINGLETON;
    }

    @Override
    public void checkDeployment(final List<Pair<State, Integer>> choice) {

    }

    @Override
    public void checkStates(final State striker, final State defender, final int tanksNumber) {

    }

    @Override
    public void endTurn() {
        this.model.shiftPlayer();
        this.statusMgr.setGameStatus(Status.DEPLOYMENT);
        this.view.updateInfoPlayer();
        this.initBattle();
    }

    @Override
    public Status getGameStatus() {
        return this.statusMgr.getGameStatus();
    }

    @Override
    public void initialization(final List<String> players) {

    }

    @Override
    public void initBattle() {

    }

    @Override
    public void registerModel(final Model model) {
        this.model = model;
    }

    @Override
    public void registerView(final View view) {
        this.view = view;
    }

    @Override
    public void tanksToMove(final int tanksNumber) {
        try {
            this.model.getAttackManager().moveTanks(tanksNumber);
        } catch (IllegalArgumentException e) {
            this.view.printError(e.getMessage());
        }
    }

    @Override
    public void tanksToMove(final State from, final State where, final int tanksNumber) {
        this.statusMgr.setGameStatus(Status.MOVEMENT);
        this.checkStates(from, where, tanksNumber);
    }

}
