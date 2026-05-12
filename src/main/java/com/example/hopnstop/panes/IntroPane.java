package com.example.hopnstop.panes;

import com.example.hopnstop.Const;
import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.Sound_Effects;
import com.example.hopnstop.scenes.*;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import static com.example.hopnstop.Sound_Effects.click;

public class IntroPane extends StackPane {

    private static final ImageView play = new ImageView(new Image("Play.png"));
    private static final ImageView tutorialButton = new ImageView(new Image("tutorial-button.png"));
    private static final ImageView settings = new ImageView(new Image("Settings.png"));
    private static final ImageView credit = new ImageView(new Image("Credits.png"));
    private static final Image Image = new Image("introBackground.png");

    public static SettingsPane settingsPane = new SettingsPane();
    public static LogoPane logo = new LogoPane();

    private static boolean tutorial;

    static {

        logo.setFontSize(90);
        logo.setFill(Color.WHITE);
        play.setFitHeight(Const.BUTTON_HEIGHT);
        play.setFitWidth(Const.BUTTON_WIDTH);

        tutorialButton.setFitHeight(Const.BUTTON_HEIGHT);
        tutorialButton.setFitWidth(Const.BUTTON_WIDTH);

        settings.setFitHeight(Const.BUTTON_HEIGHT);
        settings.setFitWidth(Const.BUTTON_WIDTH);

        settingsPane.setVisible(false);
        settingsPane.setMaxSize(400, 300);

        credit.setFitHeight(Const.BUTTON_HEIGHT);
        credit.setFitWidth(Const.BUTTON_WIDTH);
    }

    public IntroPane(){

        BackgroundImage bgImage = new BackgroundImage(
                Image,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, true, true, false, true)
        );
        this.setBackground(new Background(bgImage));


        Const.hoverFloat(play);
        Const.hoverFloat(tutorialButton);
        Const.hoverFloat(settings);
        Const.hoverFloat(credit);

        VBox vBox = new VBox(logo, play, tutorialButton, settings, credit);

        vBox.setSpacing(30);
        vBox.setAlignment(Pos.CENTER);
        this.getChildren().add(vBox);
        this.getChildren().add(settingsPane);

        play.setOnMouseClicked(e-> {
            PlayPane.reset();
            Sound_Effects.play(click);
            Main_Menu.mainStage.setScene(new PlayScene());
            tutorial = false;
        });

        tutorialButton.setOnMouseClicked(e -> {
            Sound_Effects.play(click);
            Main_Menu.mainStage.setScene(new TutorialScene());
            tutorial = true;
        });

        settings.setOnMouseClicked(e -> {
            Main_Menu.pane = "intro";
            Sound_Effects.play(click);
            settingsPane.setVisible(true);
        });

        credit.setOnMouseClicked(e->{
            Sound_Effects.play(click);
            Main_Menu.mainStage.setScene(new CreditScene());

        });
    }

    public static boolean isTutorial() {
        return tutorial;
    }
}