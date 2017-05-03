package view.playersetup;

import javafx.scene.control.Label;
import utils.enumerations.MapType;

/**
 * 
 * Custom label with linked a MapType value.
 *
 */
public final class Map extends Label {

    private final String mapType;

    private static final Map CLASSIC = new Map(MapType.ClassicMap);

    private Map(final MapType map) {
       this.setText(map.toString());
       this.mapType = map.getMapInitFile();
    }

    /**
     * 
     * Instance method to get map file path.
     * 
     * @return
     *          Map file path as a String object.
     * 
     */
    public  String getFilePath() {
        return mapType;
    }

    /**
     * 
     * Static method taht returns classic map.
     * 
     * @return
     *          Risk classic map.
     * 
     */
    public static Map getClassicMap() {
        return Map.CLASSIC;
    }
}
