package model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * 
 *
 */
public final class LoadingManager {

    private static class LoadingManagerHolder {
        private static final LoadingManager SINGLETON = new LoadingManager();
    }

    private LoadingManager() {
    }

    /**
     * 
     * @return The instance of the LoadingManager
     */
    public static LoadingManager getInstance() {
        return LoadingManagerHolder.SINGLETON;
    }

    /**
     * 
     * @param memento
     *            The memento to save.
     * @param fileName
     *            The name of the file in which need to be saved.
     */
    public void saveGame(final ModelMemento memento, final String fileName) {
        try {
            final FileOutputStream fileOut = new FileOutputStream(fileName);
            final ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(memento);
            out.close();
            fileOut.close();
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    /**
     * 
     * @param pathName
     *          The path where the file is stored.
     * @return
     *          The ModelMemento saved in that file.
     */
    public ModelMemento loadGame(final String pathName) {
        ModelMemento memento = null;
        try {
            final FileInputStream fileIn = new FileInputStream(new File(pathName));
            final ObjectInputStream in = new ObjectInputStream(fileIn);
            memento = (ModelMemento) in.readObject();
            in.close();
            fileIn.close();
        } catch (IOException i) {
            i.printStackTrace();
        } catch (ClassNotFoundException c) {
            c.printStackTrace();
        }
        return memento;
    }
}
