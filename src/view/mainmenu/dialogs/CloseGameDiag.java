package view.mainmenu.dialogs;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDialog;
import com.jfoenix.controls.JFXDialogLayout;

import javafx.application.Platform;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

/**
 * 
 * Class for dialog...
 *
 */
public class CloseGameDiag extends JFXDialog {

    private static final Text TITLE = new Text("Close Game?");
    private static final Text BODY = new Text("Are you sure you want to exit?");
    private static final JFXButton OK_BUTTON = new JFXButton("Yes!");
    private static final JFXButton NO_BUTTON = new JFXButton("Nope!");
    private static final JFXDialogLayout diagContent = new JFXDialogLayout();

    /**
     * 
     * Class Constructor.
     * 
     * @param diagContainer
     *                      Dialogbox container. Has to be a StackPane.
     * 
     */
    public CloseGameDiag(final StackPane diagContainer) {
      super(diagContainer, CloseGameDiag.diagContent, JFXDialog.DialogTransition.CENTER);
      diagContent.setHeading(CloseGameDiag.TITLE);
      diagContent.setBody(CloseGameDiag.BODY);
      diagContent.setActions(CloseGameDiag.OK_BUTTON, CloseGameDiag.NO_BUTTON);
      this.registerListeners();
    }

    /**
     * 
     * Register listeners of two buttons (Ok/No).
     * 
     */
    private void registerListeners() {
        CloseGameDiag.OK_BUTTON.setOnMouseClicked(e -> {
            Platform.exit();
            System.exit(0);
        });

        CloseGameDiag.NO_BUTTON.setOnMouseClicked(e -> {
            this.close();
        });
    }
}
