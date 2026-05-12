package com.example.hopnstop.panes;

import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.Sound_Effects;
import com.example.hopnstop.scenes.IntroScene;
import com.example.hopnstop.scenes.PlayScene;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import static com.example.hopnstop.Sound_Effects.click;

public class EndPane extends StackPane {

    private static final ImageView background = new ImageView(new Image("background.jpg"));

    private static final ImageView home = new ImageView(new Image("LongHome.png"));
    private static final ImageView rematch = new ImageView(new Image("Rematch.png"));

    private static HBox hBox = new HBox(home, rematch);

    private static VBox vBox = new VBox();
    public static Text winner = new Text("It's a Tie!!!");
    public static Text subText = new Text("You Ran Out Of Time.... Better luck next time!!!");

    private static final ImageView close = new ImageView(new Image("close.png"));


    static {
        background.setFitWidth(500);
        background.setFitHeight(300);

        home.setFitHeight(48);
        home.setFitWidth(130);
        rematch.setFitHeight(48);
        rematch.setFitWidth(130);

        // Create a clipping shape (rounded rectangle)
        Rectangle clip = new Rectangle(500, 300);
        clip.setArcWidth(35); // Adjust the corner roundness
        clip.setArcHeight(35);

        // Apply the clip to the background image
        background.setClip(clip);

        close.setFitHeight(70);
        close.setFitWidth(70);
        close.setPickOnBounds(true);
        StackPane.setAlignment(close, Pos.TOP_RIGHT);
//        close.setX(440);
//        close.setY(-10);

        winner.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 40));
        winner.setStroke(Color.WHITE);
        winner.setStrokeWidth(0.8);
        winner.setFill(Color.CHOCOLATE);

        subText.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 16));
        subText.setStroke(Color.WHITE);
        subText.setStrokeWidth(0.5);
        subText.setFill(Color.CHOCOLATE);

        hBox.setSpacing(25);
        hBox.setAlignment(Pos.CENTER);

        vBox.getChildren().addAll(winner, subText, hBox);
        vBox.setSpacing(35);
        vBox.setAlignment(Pos.CENTER);
    }

    public EndPane() {

        close.setOnMouseClicked(e -> {
            Sound_Effects.play(click);
            CheckerBoardPane.endPane.setVisible(false);
        });

        home.setOnMouseClicked(e -> {
            Main_Menu.mainStage.setScene(new IntroScene());
        });

        rematch.setOnMouseClicked(e -> {
            CheckerBoardPane.endPane.setVisible(false);
            PlayPane.reset();
        });

        this.setBorder(new Border(new BorderStroke(Color.GRAY, BorderStrokeStyle.SOLID, new CornerRadii(20), new BorderWidths(4), null)));
        this.getChildren().addAll(background, vBox, close);
    }
}
