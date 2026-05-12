package com.example.hopnstop.panes;

import com.example.hopnstop.Const;
import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.Sound_Effects;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.io.File;
import java.util.ArrayList;

import static com.example.hopnstop.Sound_Effects.cheer;

public class CreditPane extends BorderPane{

    private static final LogoPane logo = new LogoPane();

    private static final Text credits = new Text("Credits");
    private static final Text developers = new Text("Developers");
    private static final Text gcMembers = new Text("   Muznah Adil\nRayyan Ali Khan\n Sanaa Alkhodor");
    private static final Text resourcesLabel = new Text("Resources");

    private static final Text resources1 = new Text("Checker Board");
    private static final Text resources2 = new Text("Pieces");
    private static final Text resources3 = new Text("Sounds");
    private static final Text resources4 = new Text("Animations");
    private static final Text resources5 = new Text("Icons");
    private static final Text resources6 = new Text("Images");
    private static final Text resources7 = new Text("Buttons");
    private static final Text resources8 = new Text("pixlr.com");
    private static final Text resources9 = new Text("icon.Kitchen");
    private static final Text resources10 = new Text("clickminded.com");
    private static final Text resources11 = new Text("pixabay.com");
    private static final VBox resources = new VBox(resources1, resources2, resources3, resources4, resources5, resources6, resources7, resources8, resources9, resources10, resources11);
    private static final Font fDefault = Font.font("Times New Roman", FontWeight.NORMAL, FontPosture.ITALIC, 35);

    protected static final ArrayList<Object> texts = new ArrayList<>();

    private static final File song = new File("Music/Crowd.mp3");
    private static final Media media = new Media(song.toURI().toString());
    private static final MediaPlayer mediaPlayer = new MediaPlayer(media);
    private static final StackPane textContainer = new StackPane();


    public CreditPane() {

        PauseTransition pause2 = new PauseTransition(Duration.seconds(38));

        pause2.setOnFinished(event -> {
            Main_Menu.mainStage.setScene(Main_Menu.game);
        });

        // Start the pause transition
        pause2.play();


        logo.setFontSize(115);
        logo.setFill(Color.WHITE);

        credits.setFont(Font.font("Tahoma", FontWeight.BOLD, FontPosture.REGULAR, 60));
        credits.setFill(Color.DEEPPINK);

        developers.setFont(Font.font("Tahoma", FontWeight.BOLD, FontPosture.REGULAR, 60));
        developers.setFill(Color.DEEPPINK);

        gcMembers.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.REGULAR, 40));
        gcMembers.setFill(Color.WHITE);
        gcMembers.setLineSpacing(10);


        resourcesLabel.setFont(Font.font("Tahoma", FontWeight.BOLD, FontPosture.REGULAR, 60));
        resourcesLabel.setFill(Color.DEEPPINK);

        resources1.setFont(fDefault);
        resources1.setFill(Color.WHITE);

        resources2.setFont(fDefault);
        resources2.setFill(Color.WHITE);

        resources3.setFont(fDefault);
        resources3.setFill(Color.WHITE);

        resources4.setFont(fDefault);
        resources4.setFill(Color.WHITE);

        resources5.setFont(fDefault);
        resources5.setFill(Color.WHITE);

        resources6.setFont(fDefault);
        resources6.setFill(Color.WHITE);

        resources7.setFont(fDefault);
        resources7.setFill(Color.WHITE);

        resources8.setFont(fDefault);
        resources8.setFill(Color.WHITE);

        resources9.setFont(fDefault);
        resources9.setFill(Color.WHITE);

        resources10.setFont(fDefault);
        resources10.setFill(Color.WHITE);

        resources11.setFont(fDefault);
        resources11.setFill(Color.WHITE);
        resources.setAlignment(Pos.CENTER);
        resources.setSpacing(20);

        Const.ColorChange(credits);
        Const.ColorChange(developers);
        Const.ColorChange(resourcesLabel);

        TranslateTransition onScreen = new TranslateTransition(Duration.seconds(1.5), logo);
        onScreen.setFromX(0);
        onScreen.setFromY(600);
        onScreen.setToX(0);
        onScreen.setToY(0);

        ScaleTransition scale = new ScaleTransition(Duration.seconds(2), logo);
        scale.setByX(0.5);
        scale.setByY(0.5);
        scale.setAutoReverse(true);
        scale.setCycleCount(2);

        TranslateTransition offScreen = new TranslateTransition(Duration.seconds(1.5), logo);
        offScreen.setFromX(0);
        offScreen.setFromY(0);
        offScreen.setToX(0);
        offScreen.setToY(-600);

        SequentialTransition sequentialTransition = new SequentialTransition(onScreen, scale, offScreen);
        sequentialTransition.setCycleCount(1);
        sequentialTransition.setInterpolator(Interpolator.LINEAR);
        // sequentialTransition.play();

        texts.add(logo);
        texts.add(credits);
        texts.add(developers);
        texts.add(gcMembers);
        texts.add(resourcesLabel);
        texts.add(resources);

        this.setCenter(textContainer);
        this.setBackground(Background.fill(Color.BLACK));
        SequentialTransition mainSequence = new SequentialTransition();
        SequentialTransition resourceSequence = new SequentialTransition();

        for (int i = 0; i < texts.size(); i++) {
            if (texts.get(i) instanceof Node node) {
                textContainer.getChildren().add(node);
                node.setVisible(false);

                PauseTransition pause = new PauseTransition(Duration.seconds(i*2.5));

                if (node == resources) {
                    PauseTransition pauseBefore = new PauseTransition(Duration.seconds(0.2));
                    pauseBefore.setOnFinished(e -> {
                        node.setVisible(true);
                        resourceTransition(node);
                    });

                    resourceSequence.getChildren().add(pauseBefore);
                } else {
                    pause.setOnFinished(e -> {
                        node.setVisible(true);
                        TransitionIntoTheScreen(node);
                    });
                    mainSequence.getChildren().add(pause);
                }
            }
        }

        mainSequence.setOnFinished(e ->
                resourceSequence.play()
        );
        mainSequence.play();



    }


    public static void TransitionIntoTheScreen(Object var) {

        SequentialTransition sequentialTransition = null;
        if (var instanceof Node node) {
            TranslateTransition onScreen = new TranslateTransition(Duration.seconds(2.5), node);
            onScreen.setFromX(0);
            onScreen.setFromY(600);
            onScreen.setToX(0);
            onScreen.setToY(0);


            onScreen.setOnFinished(e -> {
                if (node.equals(gcMembers)) {
                    Platform.runLater(mediaPlayer::play);
                }
            });

            ScaleTransition scale = new ScaleTransition(Duration.seconds(1), node);
            scale.setByX(0.5);
            scale.setByY(0.5);
            scale.setAutoReverse(true);
            scale.setCycleCount(2);

            TranslateTransition offScreen = new TranslateTransition(Duration.seconds(0.5), node);
            offScreen.setFromX(0);
            offScreen.setFromY(0);
            offScreen.setToX(0);
            offScreen.setToY(-600);

            offScreen.setOnFinished(e -> {
                Parent parent = node.getParent();
                if (parent instanceof BorderPane borderParent) {
                    borderParent.getChildren().remove(node);
                } else if (parent instanceof StackPane stackPaneParent) {
                    stackPaneParent.getChildren().remove(node);
                }
            });

            sequentialTransition = new SequentialTransition(onScreen, scale, offScreen);
            sequentialTransition.setCycleCount(1);
            sequentialTransition.setInterpolator(Interpolator.LINEAR);
            sequentialTransition.play();

        }

    }

    public static void resourceTransition(Object var){
        SequentialTransition sequentialTransition = null;
        if (var instanceof Node node){
            TranslateTransition onScreen = new TranslateTransition(Duration.seconds(5), node);
            onScreen.setFromX(0);
            onScreen.setFromY(900);

            TranslateTransition offScreen = new TranslateTransition(Duration.seconds(8), node);
            offScreen.setToX(0);
            offScreen.setToY(-900);

            sequentialTransition = new SequentialTransition(onScreen, offScreen);
            sequentialTransition.setCycleCount(1);
            sequentialTransition.setInterpolator(Interpolator.LINEAR);
            sequentialTransition.play();
        }
    }


}
