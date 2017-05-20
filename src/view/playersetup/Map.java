package view.playersetup;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.control.Label;
import utils.enumerations.MapType;

/**
 * 
 * Custom label that display in map chooser a map.
 * Each map is linked with his specified {@link MapType}.
 * <p>
 * @see MapType
 *
 */
public final class Map extends Label {

    private final String mapPath;
    private final MapType mapType;

    private static final List<Map> MAPLIST = new ArrayList<>();
    private static final Map CLASSIC = new Map(MapType.ClassicMap);

    private Map(final MapType map) {
       this.setText(map.toString());
       this.mapPath = map.getMapInitFile();
       this.mapType = map;
       MAPLIST.add(this);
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
        return mapPath;
    }

    /**
     * 
     * Instance method to get MapType object.
     * 
     * @return
     *          MapType linked to the object.
     * 
     */
    public  MapType getMapType() {
        return this.mapType;
    }

    /**
     * 
     * Static method that returns classic map.
     * 
     * @return
     *          Risk classic map.
     * 
     */
    public static Map getClassicMap() {
        return Map.CLASSIC;
    }
    
    public static Map getMapFromMapType(final MapType mapType) throws Exception {
        return Map.MAPLIST.stream().filter(m -> m.getMapType().equals(mapType)).findFirst().orElseThrow(Exception::new);
    }
}
