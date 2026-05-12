package com.example.hopnstop.panes;

import com.example.hopnstop.Background_Music;
import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.Sound_Effects;
import com.example.hopnstop.scenes.LoginScene;
import com.example.hopnstop.scenes.SignUpScene;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;

import static com.example.hopnstop.Sound_Effects.click;

public class SettingsPane extends StackPane {

    private static ImageView background = new ImageView(new Image("background.jpg"));

    private static VBox vBox = new VBox();
    private static  Text title = new Text("Settings");

    private static  ImageView close = new ImageView(new Image("close.png"));

    private static  Image onButton = new Image("On_Button.png");
    private static  Image offButton = new Image("Off_Button.png");

    private static  ImageView sign_up = new ImageView(new Image("sign-up.png"));
    private static  ImageView login = new ImageView(new Image("login.png"));
    private static HBox signlogBox = new HBox(sign_up, login);

    private static  Text sound = new Text("Sounds ");
    private static  ImageView soundButton = new ImageView(onButton);
    private static  Text music = new Text("Music");
    private static  ImageView musicButton = new ImageView(onButton);

    private static HBox soundBox = new HBox(sound, soundButton);
    private static HBox musicBox = new HBox(music, musicButton);

    private static  ImageView line = new ImageView(new Image("line.png"));

    public SettingsPane() {
        background = new ImageView(new Image("background.jpg"));

        background.setFitWidth(400);
        background.setFitHeight(500);

        // Create a clipping shape (rounded rectangle)
        Rectangle clip = new Rectangle(400, 500);
        clip.setArcWidth(35); // Adjust the corner roundness
        clip.setArcHeight(35);

        // Apply the clip to the background image
        background.setClip(clip);

        vBox = new VBox();
        title = new Text("Settings");

        close = new ImageView(new Image("close.png"));

        sign_up = new ImageView(new Image("sign-up.png"));
        login = new ImageView(new Image("login.png"));
        signlogBox = new HBox(sign_up, login);

        sound = new Text("Sounds ");
        soundButton = new ImageView(onButton);
        music = new Text("Music");
        musicButton = new ImageView(onButton);

        soundBox = new HBox(sound, soundButton);
        musicBox = new HBox(music, musicButton);

        line = new ImageView(new Image("line.png"));

        close.setFitHeight(70);
        close.setFitWidth(70);
        close.setPickOnBounds(true);
        StackPane.setAlignment(close, Pos.TOP_RIGHT);

        title.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 45));
        title.setStroke(Color.WHITE);
        title.setStrokeWidth(0.8);
        title.setFill(Color.CHOCOLATE);

        sign_up.setFitHeight(45);
        sign_up.setFitWidth(85);
        login.setFitHeight(45);
        login.setFitWidth(85);
        signlogBox.setSpacing(28);
        signlogBox.setAlignment(Pos.CENTER);

        sound.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 23));
        sound.setFill(Color.CHOCOLATE);
        sound.setStroke(Color.WHITE);
        sound.setStrokeWidth(0.7);
        soundButton.setFitWidth(70);
        soundButton.setFitHeight(50);
        soundBox.setSpacing(20);
        soundBox.setAlignment(Pos.CENTER);

        music.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.REGULAR, 23));
        music.setFill(Color.CHOCOLATE);
        music.setStroke(Color.WHITE);
        music.setStrokeWidth(0.7);
        musicButton.setFitWidth(70);
        musicButton.setFitHeight(50);
        musicBox.setSpacing(40);
        musicBox.setAlignment(Pos.CENTER);

        line.setFitHeight(50);
        line.setFitWidth(400);

        VBox vbox2 = new VBox(soundBox, musicBox);
        vbox2.setSpacing(25);

        vBox.getChildren().addAll(title, signlogBox, vbox2, line);
        vBox.setSpacing(35);
        vBox.setAlignment(Pos.CENTER);

        this.setBorder(new Border(new BorderStroke(Color.GRAY, BorderStrokeStyle.SOLID, new CornerRadii(20), new BorderWidths(4), null)));


        close.setOnMouseClicked(e -> {
            Sound_Effects.play(click);

            if (Main_Menu.pane == "intro") {
                IntroPane.settingsPane.setVisible(false);
            } else if (Main_Menu.pane == "play") {
                PlayPane.settingsPane.setVisible(false);
                PlayPane.timer.time.play();
            } else if (Main_Menu.pane == "tutorial") {
                TutorialPane.settingsPane.setVisible(false);
            }
        });

        soundButton.setOnMouseClicked(e -> {
            if (soundButton.getImage() == onButton) {
                soundButton.setImage(offButton);
                Sound_Effects.stop();
            } else {
                soundButton.setImage(onButton);
                Sound_Effects.resume();
            }
        });

        musicButton.setOnMouseClicked(e -> {
            if (musicButton.getImage() == onButton) {
                musicButton.setImage(offButton);
                Background_Music.stop();
            } else {
                musicButton.setImage(onButton);
                Background_Music.play();
            }
        });

        sign_up.setOnMouseClicked(e->{
            Sound_Effects.play(click);
            Main_Menu.mainStage.setScene(new SignUpScene());
        });

        login.setOnMouseClicked(e->{
            Sound_Effects.play(click);
            Main_Menu.mainStage.setScene(new LoginScene());
        });


        this.getChildren().addAll(background, vBox, close);
    }
}
