package controller;

import model.Model;
import view.View;

/**
 * Manages the deployment of the pre-game tanks.
 * Manages Model and View depending on the choices made.
 */
public class StatesArmer extends Thread {

    private Model model;
    private View view;

    /**
     * Creates a new StatesArmer.
     * @param m
     *         the reference to the Model.
     * @param v
     *         the reference to the View.
     */
    public StatesArmer(final Model m, final View v) {
        this.model = m;
        this.view = v;
    }

    @Override
    public void run() {
        StatusManager statusMgr = StatusManagerImpl.getStatusManager();

        while (!this.model.getDeployManager().isDeploymentPhaseFinished()) {
            this.model.getDeployManager().setTanksToDeploy();
            if (this.model.getActualPlayer().isAI()) {
              //The actual player is a AI.
                this.view.updateStates(this.model.getAIManager().deployTanks());
            } else { //The actual player is a normal user.
                try {
                    this.view.deployTanks();
                    ControllerImpl.getController().getSemaphore().acquire();
                } catch (InterruptedException e) { }
            }
            this.model.shiftPlayer();
            this.view.updateInfoPlayer();
        }
        statusMgr.setGameStatus(Status.DEPLOYMENT);
        this.model.reorganize();
    }

}
