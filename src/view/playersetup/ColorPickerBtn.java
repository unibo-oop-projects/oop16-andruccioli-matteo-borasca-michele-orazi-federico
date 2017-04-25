package view.playersetup;

import com.jfoenix.controls.JFXButton;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Paint;
import utils.enumerations.Color;

/**
 * 
 * Class that represent a custom impl of a button.
 *
 */
public class ColorPickerBtn extends JFXButton {

    private static Color value;

    /**
     * 
     * Class constructor.
     * 
     * @param bkgColor
     *                  Button's backgroud color.
     * 
     * @param value
     *                  Button's color value.
     * 
     */
    public ColorPickerBtn(final Paint bkgColor, final Color value) {
        super();
        this.setBackground(new Background(new BackgroundFill(bkgColor, null, null)));
        this.setValue(value);
    }

    private void setValue(final Color value) {
        ColorPickerBtn.value = value;
    }

    /**
     * 
     * Getter of value.
     * 
     * @return
     *          Return button's color value.
     * 
     */
    public Color getValue() {
        return ColorPickerBtn.value;
    }

}
