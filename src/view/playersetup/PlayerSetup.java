package view.playersetup;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXCheckBox;
import com.jfoenix.controls.JFXSnackbar;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.controls.JFXTreeTableColumn;
import com.jfoenix.controls.JFXTreeTableView;
import com.jfoenix.controls.datamodels.treetable.RecursiveTreeObject;
import com.jfoenix.validation.RequiredFieldValidator;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 * 
 * This class is responsible of the creation of player list (on user interaction).
 *
 */
public class PlayerSetup extends Application {

    private static final double WIDTH = 900;
    private static final double HEIGHT = 600;
    private static final double SPACING = 23.0;
    private static final double PADDING = 25.0;
    private static final double INSETS = 25.0;
    private static final double COLOR_COLUMN_WIDTH = 100;
    private static final double TYPE_COLUMN_WIDTH = 110;

    private static final int N_PLAYERS = 6;

    private final TreeItem<TempPlayer> root = new TreeItem<>(new TempPlayer("Players", null, false));
    private final JFXTreeTableView<TempPlayer> playerView = new JFXTreeTableView<>(root); 

    @Override
    public void start(final Stage stage) {
        final BorderPane mainPane = new BorderPane();
        final JFXSnackbar snackbar = new JFXSnackbar(mainPane);
        final Scene scene = new Scene(mainPane, PlayerSetup.WIDTH, PlayerSetup.HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Risiko!!");
        scene.getStylesheets().add("/Style.css");

/* First Row */
        final HBox dataContainer = new HBox(PlayerSetup.SPACING);
        dataContainer.setPadding(new Insets(PlayerSetup.PADDING));
        dataContainer.setAlignment(Pos.CENTER_LEFT);

        /* Text Field */
        final JFXTextField nameField = new JFXTextField("Insert player name");
        final RequiredFieldValidator validator = new RequiredFieldValidator();
        validator.setMessage("Name can't be a blank space!");
        nameField.getValidators().add(validator);
        nameField.focusedProperty().addListener((o, oldVal, newVal)-> {
            if (!newVal) {
                nameField.validate();
            }
        });

        /* Color Picker */
        final ColorPicker colorPicker = new ColorPicker();
        colorPicker.getStyleClass().add("color-picker");

        /* Player Type Chooser */
        final JFXCheckBox isAICheckBox = new JFXCheckBox("CPU Controlled");


        /* Add Button */
        final StackPane addBtnContainer = new StackPane();
        final JFXButton addBtn = new JFXButton("Add");
        addBtnContainer.getChildren().add(addBtn);
        addBtnContainer.setAlignment(Pos.CENTER_RIGHT);

        /* Adding add btn listener */
        addBtn.setOnMouseClicked(e -> {
            if (!(nameField.getText().isEmpty()) && colorPicker.getColor().isPresent()) {
                addTempPlayer(nameField.getText(), colorPicker.getColor().get(), isAICheckBox.isSelected());
                ColorPicker.getButtonList().stream().filter(bt -> bt.getBackground().getFills().get(0).getFill().equals(colorPicker.getColor().get())).findAny().ifPresent(c -> {
                    c.setDisable(true);
                    nameField.setText("");
                    colorPicker.reset();
                    isAICheckBox.setSelected(false);
                    });
                } else {
                    if (nameField.getText().isEmpty()) {
                        snackbar.show("Please insert a valid name!", 1000);
                    } else 
                    if (!colorPicker.getColor().isPresent()) {
                        snackbar.show("Please select a valid color!", 1000);
                    }
                }
            if (this.root.getChildren().size() == N_PLAYERS) {
                addBtn.setDisable(true);
            }
        });

        /* Setting up nodes container */
        dataContainer.getChildren().addAll(nameField, colorPicker, isAICheckBox, addBtnContainer);
        dataContainer.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(nameField, Priority.ALWAYS);
        HBox.setHgrow(colorPicker, Priority.ALWAYS);
        HBox.setHgrow(isAICheckBox, Priority.ALWAYS);
        HBox.setHgrow(addBtnContainer, Priority.ALWAYS);

/* Table */
        final JFXTreeTableColumn<TempPlayer, String> playerNameCol = new JFXTreeTableColumn<>("Name");
        playerNameCol.setCellValueFactory((
                TreeTableColumn.CellDataFeatures<TempPlayer, String> param) -> new ReadOnlyStringWrapper(
                param.getValue().getValue().name));

        final JFXTreeTableColumn<TempPlayer, Circle> playerColorCol = new JFXTreeTableColumn<>("Color");
        playerColorCol.setCellValueFactory((
                TreeTableColumn.CellDataFeatures<TempPlayer, Circle> param) -> new ReadOnlyObjectWrapper<Circle>(
                        new Circle(4, param.getValue().getValue().color)));

        final JFXTreeTableColumn<TempPlayer, String> playerTypeCol = new JFXTreeTableColumn<>("Type");
        playerTypeCol.setCellValueFactory((
                TreeTableColumn.CellDataFeatures<TempPlayer, String> param) -> new ReadOnlyStringWrapper(
                param.getValue().getValue().isAI.toString()));

        /* Styling columns */
        playerColorCol.setPrefWidth(COLOR_COLUMN_WIDTH);
        playerColorCol.setResizable(false);

        playerTypeCol.setPrefWidth(TYPE_COLUMN_WIDTH);
        playerTypeCol.setResizable(false);

        playerNameCol.setPrefWidth(WIDTH - (COLOR_COLUMN_WIDTH + TYPE_COLUMN_WIDTH));
        playerNameCol.setResizable(false);

        playerView.getStyleClass().add("tree-table-view");
        playerView.setShowRoot(false);
        playerView.getColumns().addAll(playerNameCol, playerColorCol, playerTypeCol);
        playerView.setEditable(true);

/* Start Button Row */
        final StackPane startBtnContainer = new StackPane();
        final JFXButton startGame = new JFXButton("Start!");
        startBtnContainer.setAlignment(Pos.CENTER);
        StackPane.setMargin(startGame, new Insets(INSETS));
        startBtnContainer.getChildren().add(startGame);
        registerListener(startGame);

        mainPane.setTop(dataContainer);
        mainPane.setCenter(playerView);
        mainPane.setBottom(startBtnContainer);

        stage.setResizable(false);
        stage.show();
    }

    /*private void registerListener(final JFXButton btn) {
        root.getChildren().stream().forEachOrdered(p -> {
            
        });
    }
    */
    private class TempPlayer extends RecursiveTreeObject<TempPlayer> {

        private final String name;
        private final Paint color;
        private final Boolean isAI;

        TempPlayer(final String name, final Paint color, final Boolean isAI) {
            this.name = name;
            this.color = color;
            this.isAI = isAI;
        }

    }

    private void addTempPlayer(final String name, final Paint color, final Boolean isAI) {
        root.getChildren().add(new TreeItem<>(new TempPlayer(name, color, isAI)));
        playerView.refresh();
    }

  //To Be Removed...
    public static void main(String[] args) {
        Application.launch(args);

    }
}
