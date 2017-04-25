package view.playersetup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPopup;
import com.jfoenix.controls.JFXPopup.PopupHPosition;
import com.jfoenix.controls.JFXPopup.PopupVPosition;

import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

/**
 * 
 * Javadoc comment.
 *
 */
public class ColorPicker extends JFXButton {

    private static Optional<Paint> color = Optional.empty();
    private static final int N_COLOR = 6;
    private static final int TILE_GAP = 10;
    private static final int INSETS = 7;
    private static final ArrayList<Paint> COLOR_LIST = new ArrayList<>(Arrays.asList(Paint.valueOf("#303F9F"), Paint.valueOf("#C2185B"), Paint.valueOf("#FDD835"), Paint.valueOf("#388E3C"), Paint.valueOf("#000000"), Paint.valueOf("#D32F2F")));
    private static final ArrayList<JFXButton> BUTTON_LIST = new ArrayList<>();

    /**
     * 
     * CLass constructor.
     * 
     */
    public ColorPicker() {
        super("Color");
        initialize();
    }

    private void initialize() {
        final TilePane colorPalette = new TilePane(TILE_GAP, TILE_GAP);
        colorPalette.setPadding(new Insets(INSETS));
        colorPalette.setPrefColumns(3);
        final JFXPopup popup = new JFXPopup(colorPalette);

        this.setOnAction((e)-> popup.show(this, PopupVPosition.TOP, PopupHPosition.LEFT));

        for (int i = 0; i < N_COLOR; i++) {
            final JFXButton bt = new JFXButton();
            BUTTON_LIST.add(bt);
            bt.setShape(new Circle(4));
            //bt.setButtonType(ButtonType.RAISED);
            bt.setBackground(new Background(new BackgroundFill(COLOR_LIST.get(i), null, null)));
            bt.setOnAction(e -> {
                setColor(Optional.of(bt.getBackground().getFills().get(0).getFill()));
                //this.setBackground(new Background(bt.getBackground().getFills().get(0)));
                popup.hide();
            });
            colorPalette.getChildren().add(bt);
        }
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
    public static ArrayList<JFXButton> getButtonList() {
        return ColorPicker.BUTTON_LIST;
    }

    /**
     * 
     * Reset the color button and the color selection.
     * 
     */
    public void reset() {
        setColor(Optional.empty());
        this.applyCss();
    }

    private void setColor(final Optional<Paint> color) {
        ColorPicker.color = color;
        }

}
