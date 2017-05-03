package view.gamescreen;

import com.jfoenix.controls.JFXButton;

import javafx.scene.control.ContentDisplay;
import javafx.scene.image.ImageView;

/**
 * 
 * Tank icon that gives info about the number of available tanks in a state.
 *
 */
public class TankIcon extends JFXButton {

    private int tanks;
    private static final double SIZE = 64;
    private static final String LOGO_PATH = "/images/logo.png";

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
        this.setGraphic(new ImageView(getClass().getResource(LOGO_PATH).toExternalForm()));
        this.setContentDisplay(ContentDisplay.CENTER);
        this.setLayoutX(container.getLayoutBounds().getMinX() + container.getLayoutBounds().getWidth() / 2 - this.getPrefWidth() / 2);
        this.setLayoutY(container.getLayoutBounds().getMinY() + container.getLayoutBounds().getHeight() / 2 - this.getPrefHeight() / 2);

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
}
