package controller;

import model.Model;
import view.View;

/**
 * Manages the deployment of tanks at the beginning of a player's turn.
 * Allows the player to deploy a number of tanks depending on the amount of States and Regions under his control 
 * and if the player desires to use a combination of cards it allows to make it. It controls the correctness of
 * this choice making use of {@link TanksAnalyst}.
 */
public class TanksDealer extends Thread {

    private Model model;
    private View view;

    /**
     * Creates a new TanksDealer.
     * @param m
     *         the reference to the Model.
     * @param v
     *         the reference to the View.
     */
    public TanksDealer(final Model m, final View v) {
        this.model = m;
        this.view = v;
    }

    @Override
    public void run() {
        this.model.getDeployManager().setTanksToDeploy();
        if (this.model.getActualPlayer().isAI()) {  //The actual player is a AI.
            this.view.updateStates(this.model.getAIManager().deployTanks());
            StatusManager.getStatusManager().setGameStatus(Status.ATTACK);
            ControllerFactory.getController().startBattlePhase();
        } else {  //The actual player is a normal user.
            try {
                this.view.deployTanks();
                ControllerFactory.getController().getSemaphore().acquire();
                this.view.updateStates();
                StatusManager.getStatusManager().setGameStatus(Status.ATTACK);
            } catch (InterruptedException e) { }
        }
    }

}
