package model;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.lang3.tuple.Triple;

import utils.enumerations.Color;
import utils.enumerations.ControlType;
import utils.enumerations.MapType;

/**
 * Interface for {@link GameLoader} class.
 */
public interface GameLoaderInterface {

    /**
     * Initializes the game creating the basic structures for {@linkplain Model} work.
     * @param playersInfo
     *            a list of information that includes the players names associated 
     *            with their {@link Color}, and with their {@link ControlType}.
     * @param mapType
     *            the chosen map type.
     * @throws IOException
     *            when one of the initialization files not is found.
     * @return a {@link Model} already initialized.
     */
    Model initGame(List<Triple<String, Color, ControlType>> playersInfo, MapType mapType) throws IOException;

    /**
     * Loads a game previously saved.
     * @param path
     *            the path for the file to load.
     * @return a {@link Model} already initialized.
     */
    Model loadGame(File path);

}