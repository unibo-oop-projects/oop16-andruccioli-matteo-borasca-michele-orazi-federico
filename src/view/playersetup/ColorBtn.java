package view.playersetup;

import com.jfoenix.controls.JFXButton;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Paint;
import utils.enumerations.Color;

/**
 * 
 * It's a rounded button that make user choose a color. It's used in {@link ColorPicker} popup.
 *
 */
public class ColorBtn extends JFXButton {

    private Color value;

    /**
     * 
     * Class constructor.
     * 
     * @param bkgColor
     *                  Button's background color.
     * 
     * @param value
     *                  Button's color value.
     * 
     */
    public ColorBtn(final Paint bkgColor, final Color value) {
        this.setBackground(new Background(new BackgroundFill(bkgColor, null, null)));
        this.setValue(value);
    }

    private void setValue(final Color value) {
        this.value = value;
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
        return value;
    }

}
