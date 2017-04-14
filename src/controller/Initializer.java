package controller;

import java.util.List;
import model.Model;
import view.View;

/**
 * Manages the Model for: the creation of the basic structures of the game;
 * the assignment to each player the right number of States; the assignment to each State
 * of one initial tank. Manages also the View to represent the Model changes.
 */
public class Initializer extends Thread {

    private Model model;
    private View view;
    private List<String> players;

    /**
     * Creates a new Initializer.
     * @param m
     *         the reference to the Model.
     * @param v
     *         the reference to the View.
     * @param players
     *         the references to the informations of players used to create 
     *         a list of {@link model.Player}.
     */
    public Initializer(final Model m, final View v, final List<String> players) {
        this.model = m;
        this.view = v;
        this.players = players;
    }

    @Override
    public void run() {
        this.model.initGame(this.players);
        this.view.setGameList(this.model.getPlayers(), this.model.getStates(), this.model.getAttackManager());
        this.view.updateStates();
        this.view.updateInfoPlayer();
        new StatesArmer(this.model, this.view).start();
    }

}
