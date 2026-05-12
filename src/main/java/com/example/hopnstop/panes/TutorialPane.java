package com.example.hopnstop.panes;

import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.scenes.IntroScene;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class TutorialPane extends GridPane {

    public static ImageView home = new ImageView(new Image("HomeIcon.png"));
    public static ImageView settings = new ImageView(new Image("SettingsIcon.jpeg"));
    public static ImageView reset = new ImageView(new Image("Reset.jpeg"));
    public static SettingsPane settingsPane = IntroPane.settingsPane;

    private static StackPane pane = new StackPane();
    private static TutorialBoard board = new TutorialBoard();

    private static Text redCaptures = new Text("0");
    private static Text blackCaptures = new Text("0");
    private static VBox captures = new VBox(redCaptures, blackCaptures);

    static {
        settingsPane.setVisible(false);
        settingsPane.setMaxSize(400, 300);

        reset.setFitHeight(60);
        reset.setFitWidth(60);

        settings.setFitHeight(60);
        settings.setFitWidth(60);

        home.setFitHeight(60);
        home.setFitWidth(60);

        redCaptures.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
        redCaptures.setFill(Color.WHITE);

        blackCaptures.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
        blackCaptures.setFill(Color.WHITE);

        captures.setAlignment(Pos.CENTER);
    }


    public TutorialPane() {

        this.getChildren().clear();
        pane.getChildren().clear();

        this.setPadding(new Insets(0));

        // Column Spacing
        this.setHgap(20);
        this.setVgap(20);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(20);
        ColumnConstraints col2 = new ColumnConstraints();
        col1.setPercentWidth(60);
        ColumnConstraints col3 = new ColumnConstraints();
        col1.setPercentWidth(20);

        RowConstraints row1 = new RowConstraints();
        row1.setPercentHeight(15);
        RowConstraints row2 = new RowConstraints();
        row2.setPercentHeight(85);

        this.getColumnConstraints().addAll(col1, col2, col3);
        this.getRowConstraints().addAll(row1, row2);

        pane.getChildren().addAll(settingsPane, board);

        HBox dbl = new HBox(reset, settings) ;
        dbl.setSpacing(35);
        dbl.setAlignment(Pos.CENTER);
        HBox hBox = new HBox(home, dbl);
        hBox.setSpacing(350);
        hBox.setAlignment(Pos.CENTER);

        this.add(hBox, 1 ,0);
        this.add(pane, 1, 1);
        this.add(captures, 2, 1);

        this.setPrefSize(485, 485);

        this.setBackground(new Background(new BackgroundFill(
                Color.DARKGREEN,
                new CornerRadii(0),
                new Insets(0)
        )));

        home.setOnMouseClicked(e -> {
            Main_Menu.mainStage.setScene(new IntroScene());
        });

        settings.setOnMouseClicked(e -> {
            Main_Menu.pane = "tutorial";
            settingsPane.setVisible(true);
            settingsPane.toFront();
        });

        reset.setOnMouseClicked(e -> {
            blackCaptures.setText("0");
            board.reset();
        });
    }


    public static void setBlackCaptures(int blackCaptureCount) {
        blackCaptures.setText(blackCaptureCount + " ");
    }

    public static void setRedCaptures(int redCaptureCount) {
        redCaptures.setText(redCaptureCount + " ");
    }
}
