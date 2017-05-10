package view.gamescreen;

import com.jfoenix.controls.JFXBadge;
import com.jfoenix.controls.JFXButton;

import javafx.scene.control.ContentDisplay;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

/**
 * 
 * Tank icon that gives info about the number of available tanks in a state and its owner.
 *
 */
public class TankIcon extends JFXButton {

    private int tanks;
    private static final double SIZE = 64;
    private final Circle icon = new Circle(24);

    private final JFXBadge badge = new JFXBadge(this);

    /**
     * 
     * Class constructor.
     * 
     * @param container
     *                  Icon container (in this case a state).
     * 
     */
    public TankIcon(final State container) {
        this.setPrefSize(SIZE, SIZE);
        this.setGraphic(icon);
        this.setContentDisplay(ContentDisplay.CENTER);
        this.setLayoutX(container.getLayoutBounds().getMinX() + container.getLayoutBounds().getWidth() / 2 - this.getPrefWidth() / 2);
        this.setLayoutY(container.getLayoutBounds().getMinY() + container.getLayoutBounds().getHeight() / 2 - this.getPrefHeight() / 2);
 
        badge.setText(String.valueOf(0));

        container.setIcon(this);
        this.setText(String.valueOf(tanks));
    }

    /**
     * 
     * Update the number of tanks displayed on a state.
     * 
     * @param tanks
     *              Number of tanks to be added/removed.
     * 
     */
    public void setTanks(final int tanks) {
        this.tanks = tanks;
        this.setText(String.valueOf(tanks));
    }

    /**
     * 
     * Update the color of the icon.
     * 
     * @param fill
     *              Paint value.
     * 
     */
    public void setColor(final Paint fill) {
        icon.setFill(fill);
    }

    /**
     * 
     * Badge icon getter.
     * 
     * @return
     *          State badge.
     */
    public JFXBadge getBadge() {
        return badge;
    }
}
