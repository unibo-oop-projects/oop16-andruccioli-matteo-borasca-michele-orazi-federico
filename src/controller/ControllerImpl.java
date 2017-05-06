package controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Semaphore;

import org.apache.commons.lang3.tuple.Triple;

import javafx.util.Pair;
import model.GameLoader;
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

    private Optional<Model> model;
    private Optional<View> view;
    private Semaphore sem;

    private static class LazyController {
        private static final ControllerImpl SINGLETON = new ControllerImpl();
    }

    private ControllerImpl() {
        this.sem = new Semaphore(0);
        this.model = Optional.empty();
        this.view = Optional.empty();
    }

    /**
     * Getter of the object as required in singleton pattern.
     * @return the singleton object.
     */
    public static ControllerImpl getController() {
        return LazyController.SINGLETON;
    }

    @Override
    public void endTurn() {
        this.model.get().shiftPlayer();
        StatusManager.getStatusManager().setGameStatus(Status.DEPLOYMENT);
        this.view.get().updateInfoPlayer();
        this.initBattle();
    }

    @Override
    public Status getGameStatus() {
        return StatusManager.getStatusManager().getGameStatus();
    }

    @Override
    public void initialization(final List<Triple<String, Color, ControlType>> playersInfo, final MapType mapType) {
        try {
            this.registerModel(GameLoader.getGameLoader().initGame(playersInfo, mapType));
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.view.get().setGameList(this.model.get().getPlayers(), this.model.get().getStates());
        this.view.get().updateStates();
        this.view.get().updateInfoPlayer();
        this.startInitialDeploymentPhase();
    }

    @Override
    public void initBattle() {
        this.startBeginingTurnDeployment();
    }

    @Override
    public void registerModel(final Model model) {
        this.model = Optional.of(model);
    }

    @Override
    public void registerView(final View view) {
        this.view = Optional.of(view);
    }

    @Override
    public void tanksToMove(final int tanksNumber) {
        try {
            this.model.get().getAttackManager().moveTanks(tanksNumber);
        } catch (IllegalArgumentException e) {
            this.view.get().printError(e.getMessage());
        }
    }

    @Override
    public void tanksToMove(final StateInfo source, final StateInfo destination, final int tanksNumber) {
        StatusManager.getStatusManager().setGameStatus(Status.MOVEMENT);
        this.checkStates(source, destination, tanksNumber);
    }
    
    @Override
    public void checkDeployment(final List<Pair<StateInfo, Integer>> choice) {
        new TanksAnalyst(this.model.get(), this.view.get(), choice).start();
    }

    @Override
    public void checkStates(final StateInfo source, final StateInfo destination, final int tanksNumber) {
        new StatesAnalyst(this.model.get(), this.view.get(), source, destination, tanksNumber).start();
    }

    @Override
    public synchronized Semaphore getSemaphore() {
        return this.sem;
    }

    @Override
    public synchronized void startBattlePhase() {
        new BattleManager(this.model.get(), this.view.get()).start();
    }

    private void startInitialDeploymentPhase() {
        new StatesArmer(this.model.get(), this.view.get()).start();
    }

    private void startBeginingTurnDeployment() {
        new TanksDealer(this.model.get(), this.view.get()).start();
    }

}
