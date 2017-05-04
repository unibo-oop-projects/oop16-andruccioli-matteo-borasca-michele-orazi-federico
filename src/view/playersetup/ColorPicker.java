package view.playersetup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPopup;
import com.jfoenix.controls.JFXPopup.PopupHPosition;
import com.jfoenix.controls.JFXPopup.PopupVPosition;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Pair;
import utils.enumerations.Color;

/**
 * 
 * Javadoc comment.
 *
 */
public class ColorPicker extends HBox {

    private final JFXButton colorPickerBtn = new JFXButton("Color");
    private final Rectangle colorViewer = new Rectangle(20, 20);

    private static Optional<Paint> color = Optional.empty();
    private Optional<Color> value = Optional.empty();
    private static final int N_COLOR = 6;
    private static final int TILE_GAP = 10;
    private static final int INSETS = 7;
    private static final int SPACING = 15;
    private static final int RECT_ARC_SIZE = 8;
    private static final List<Pair<Paint, Color>> COLOR_LIST = new ArrayList<>(Arrays.asList(new Pair<>(Paint.valueOf("#303F9F"), Color.BLUE),
                                                                                             new Pair<>(Paint.valueOf("#C2185B"), Color.PURPLE), 
                                                                                             new Pair<>(Paint.valueOf("#FDD835"), Color.YELLOW),
                                                                                             new Pair<>(Paint.valueOf("#388E3C"), Color.GREEN),
                                                                                             new Pair<>(Paint.valueOf("#000000"), Color.BLACK),
                                                                                             new Pair<>(Paint.valueOf("#D32F2F"), Color.RED)));
    private static final List<ColorBtn> BUTTON_LIST = new ArrayList<>();

    /**
     * 
     * CLass constructor.
     * 
     */
    public ColorPicker() {
        initialize();
        this.getChildren().addAll(colorPickerBtn, colorViewer);
        this.setSpacing(SPACING);
    }

    private void initialize() {
        final TilePane colorPalette = new TilePane(TILE_GAP, TILE_GAP);
        colorPalette.setPadding(new Insets(INSETS));
        colorPalette.setPrefColumns(3);
        final JFXPopup popup = new JFXPopup(colorPalette);

        colorViewer.setArcHeight(RECT_ARC_SIZE);
        colorViewer.setArcWidth(RECT_ARC_SIZE);
        colorViewer.setFill(javafx.scene.paint.Color.TRANSPARENT);

        colorPickerBtn.setOnAction((e)-> popup.show(this, PopupVPosition.TOP, PopupHPosition.LEFT));

        for (int i = 0; i < N_COLOR; i++) {
            final ColorBtn bt = new ColorBtn(COLOR_LIST.get(i).getKey(), COLOR_LIST.get(i).getValue());
            BUTTON_LIST.add(bt);
            bt.setShape(new Circle(4));
            bt.setOnAction(e -> {
                setColor(Optional.of(bt.getBackground().getFills().get(0).getFill()));
                setValue(Optional.of(bt.getValue()));
                popup.hide();
            });
            colorPalette.getChildren().add(bt);
        }

        colorPickerBtn.getStyleClass().add("color-picker");
        this.setStyle("-fx-background-color: transparent;");
        this.setAlignment(Pos.CENTER);
    }

    /**
     * 
     * Getter of color.
     * 
     * @return
     *          The effective color chosen.
     * 
     */
    public Optional<Paint> getColor() {
        return ColorPicker.color;
    }

    /**
     * 
     * Getter for Button list.
     * 
     * @return
     *          Return the button list.
     * 
     */
    public static List<ColorBtn> getButtonList() {
        return ColorPicker.BUTTON_LIST;
    }

    /**
     * 
     * Reset the color button and the color selection.
     * 
     */
    public void reset() {
        setColor(Optional.empty());
    }

    /**
     * 
     * When a player is removed it re-enables ColorBtn button of the specified color.
     * 
     * @param color
     *              Color of the button to be re-enabled.
     * 
     */
    public void refreshButtonList(final Color color) {
        BUTTON_LIST.stream().filter(p -> p.getValue().equals(color)).findFirst().ifPresent(o ->o.setDisable(false));
    }

    private void setColor(final Optional<Paint> color) {
        ColorPicker.color = color;
        this.colorViewer.setFill(color.isPresent() ? color.get() : javafx.scene.paint.Color.TRANSPARENT);
    }

    /**
     * 
     * Getter of color value.
     * 
     * @return
     *          Return button's color value.
     * 
     */
    public Optional<Color> getValue() {
        return value;
    }

    private void setValue(final Optional<Color> value) {
        this.value = value;
    }

}
