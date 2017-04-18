package view;

import java.util.List;
import java.util.Set;

import javafx.util.Pair;
import model.PlayerInfo;
import model.StateInfo;

/**
 * 
 * 
 * Main class of program's view. It implements methods written into View interface.
 *
 */
public class ViewImpl implements View {

    private static List<PlayerInfo> playerList;
    private static Set<StateInfo> stateList;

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
    public void setGameList(final List<PlayerInfo> playerList, final Set<StateInfo> stateList) {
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
    public void updateStates(final List<Pair<StateInfo, Integer>> assignment) {
        // TODO Auto-generated method stub

    }

    @Override
    public void updateDice(final List<Pair<Integer, Integer>> diceValue) {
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
