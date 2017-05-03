package controller;

import java.util.List;
import java.util.concurrent.Semaphore;

import org.apache.commons.lang3.tuple.Triple;

import javafx.util.Pair;
import model.Model;
import model.state.StateInfo;
import utils.enumerations.Color;
import utils.enumerations.ControlType;
import utils.enumerations.MapType;
import utils.enumerations.Status;
import view.View;

/**
 * Implementation of {@link Controller} interface by using singleton pattern.
 */
public final class ControllerImpl implements Controller {

    private Model model;
    private View view;
    private Semaphore sem;

    private static class LazyController {
        private static final ControllerImpl SINGLETON = new ControllerImpl();
    }

    private ControllerImpl() {
        this.sem = new Semaphore(0);
    }

    /**
     * Getter of the object as required in singleton pattern.
     * @return the singleton object.
     */
    public static ControllerImpl getController() {
        return LazyController.SINGLETON;
    }

    @Override
    public void checkDeployment(final List<Pair<StateInfo, Integer>> choice) {
        new TanksAnalyst(this.model, this.view, choice).start();
    }

    @Override
    public void checkStates(final StateInfo source, final StateInfo destination, final int tanksNumber) {
        new StatesAnalyst(this.model, this.view, source, destination, tanksNumber).start();
    }

    @Override
    public void endTurn() {
        this.model.shiftPlayer();
        StatusManager.getStatusManager().setGameStatus(Status.DEPLOYMENT);
        this.view.updateInfoPlayer();
        this.initBattle();
    }

    @Override
    public Status getGameStatus() {
        return StatusManager.getStatusManager().getGameStatus();
    }

    @Override
    public void initialization(final List<Triple<String, Color, ControlType>> playersInfo, final MapType mapType) {
        new Initializer(this.model, this.view, playersInfo, mapType).start();
    }

    @Override
    public void initBattle() {
        new TanksDealer(this.model, this.view).start();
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
    public void tanksToMove(final StateInfo source, final StateInfo destination, final int tanksNumber) {
        StatusManager.getStatusManager().setGameStatus(Status.MOVEMENT);
        this.checkStates(source, destination, tanksNumber);
    }

    @Override
    public synchronized Semaphore getSemaphore() {
        return this.sem;
    }

    @Override
    public synchronized void startInitialDeploymentPhase() {
        new StatesArmer(this.model, this.view).start();
    }

    @Override
    public synchronized void startBattlePhase() {
        new BattleManager(this.model, this.view).start();
    }

}
