package view.gamescreen;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXSlider;

import javafx.scene.layout.HBox;
import utils.enumerations.Status;
import view.ViewImpl;

/**
 * 
 * This class represent a slider responsible of choosing the quantity of tanks to move or the quantity to attack with.
 *
 */
public class TankChooserSlider extends HBox {
 
    private final JFXSlider slider = new JFXSlider();
    private final JFXButton button = new JFXButton("OK");
    /**
     * 
     * Class constructor.
     * 
     * @param width
     *              Node width.
     * 
     */
    public TankChooserSlider(final double width) {
        registerOkBtnListener();

        this.getChildren().addAll(slider, button);
        this.setPrefWidth(width);
        this.setVisible(false);
    }


    private void registerOkBtnListener() {
        button.setOnMouseClicked(e -> {
            if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.ATTACK)) {
                ViewImpl.getIstance().getController().tanksToMove((int) slider.getValue());
            } else {
                if (ViewImpl.getIstance().getController().getGameStatus().equals(Status.MOVEMENT)) {
                    if (ViewImpl.getIstance().getAtkState().isPresent() && ViewImpl.getIstance().getDefState().isPresent()) {
                        ViewImpl.getIstance().getController().tanksToMove(ViewImpl.getIstance().getAtkState().get(), ViewImpl.getIstance().getDefState().get(), (int) slider.getValue());
                    } else {
                        ViewImpl.getIstance().printError("Please select 2 valid states!");
                    }
                }
            }
        });
    }
 
    /**
     * 
     * Slider value getter.
     * 
     * @return
     *          Return the value chosen by user.
     * 
     */
    public int getValue() {
        return (int) this.slider.getValue();
    }

    /**
     * 
     * Set max value on slider.
     * 
     */
    public void setMax() {
        switch(ViewImpl.getIstance().getAtkState().get().getTanks()) {
        case 3:
            slider.setMax(2);
            break;
        case 2:
            slider.setMax(1);
            break;
        case 1:
            slider.setMax(0);
            break;
        default:
            slider.setMax(3);
        }
    }
}
