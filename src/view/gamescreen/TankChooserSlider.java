package view.gamescreen;

import com.jfoenix.controls.JFXSlider;

import view.ViewImpl;

/**
 * 
 * This class represent a slider responsible of choosing the quantity of tanks to move or the quantity to attack with.
 *
 */
public class TankChooserSlider extends JFXSlider {

    /**
     * 
     * Class constructor.
     * 
     * @param width
     *              Node width.
     * 
     */
    public TankChooserSlider(final double width) {
        this.setPrefWidth(width);
        this.setMaxWidth(width);
        this.setVisible(false);
    }

    /**
     * 
     * Set max value on slider.
     * 
     */
    public void setMax() {
        switch(ViewImpl.getIstance().getAtkState().get().getTanks()) {
        case 3:
            this.setMax(2);
            break;
        case 2:
            this.setMax(1);
            break;
        case 1:
            this.setMax(0);
            break;
        default:
            this.setMax(3);
        }
    }
}
