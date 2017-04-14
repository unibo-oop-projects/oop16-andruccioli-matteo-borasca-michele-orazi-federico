package view;

import java.util.List;
import java.util.Set;

import javafx.util.Pair;
import model.AttackManager;
import model.Player;
import model.State;

/**
 * 
 * 
 * Main class of program's view. It implements methods written into View interface.
 *
 */
public class ViewImpl implements View {

    private static List<Player> playerList;
    private static Set<State> stateList;
    private static AttackManager attackManager;

    /**
     * 
     * Class constructor.
     * 
     */
    public ViewImpl() {

    }

    @Override
    public void startView() {
        // TODO Auto-generated method stub

    }

    @Override
    public void setGameList(final List<Player> playerList, final Set<State> stateList, final AttackManager attackManager) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateStates() {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateInfoPlayer() {
        // TODO Auto-generated method stub

    }

    @Override
    public void deployTanks() {
        // TODO Auto-generated method stub

    }

    @Override
    public void revertAction() {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateState(List<Pair<State, Integer>> assignment) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateView() {
        // TODO Auto-generated method stub

    }

    @Override
    public void printError(String error) {
        // TODO Auto-generated method stub

    }

    @Override
    public void showVictory() {
        // TODO Auto-generated method stub

    }

}
