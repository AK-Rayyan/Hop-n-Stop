package com.example.hopnstop;

import javafx.animation.*;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import javafx.util.Duration;

import java.io.File;

public class Const {

    private static String hover = new File("Music/Hover.mp4").toURI().toString();

    public static final int SCREEN_WIDTH = 1024;
    public static final int SCREEN_HEIGHT = 768;

    // Intro buttons' size
    public static final int BUTTON_HEIGHT = 70;
    public static final int BUTTON_WIDTH = 220;

    // Hover Float animation
    public static void hoverFloat(Object var) {
        if (var instanceof Node node) {
            ScaleTransition scale = new ScaleTransition(Duration.seconds(0.8), node);
            scale.setByX(0.08);
            scale.setByY(0.08);
            scale.setAutoReverse(true);

            node.setOnMouseEntered(e -> {
                Sound_Effects.play(hover);
                scale.setCycleCount(Timeline.INDEFINITE);
                scale.play();
            });

            node.setOnMouseExited(e -> {
                scale.pause();
            });
        }
    }// hoverFloat ends

    public static void ColorChange(Object var){
        SequentialTransition sequentialTransition = null;
        if (var instanceof Node node){
            FillTransition FT1 = new FillTransition(Duration.seconds(1), (Shape) node, Color.DEEPPINK, Color.BLUE);
            FillTransition FT2 = new FillTransition(Duration.seconds(1), (Shape) node, Color.BLUE, Color.GREEN);
            FillTransition FT3 = new FillTransition(Duration.seconds(1), (Shape) node, Color.GREEN, Color.RED);
            FillTransition FT4 = new FillTransition(Duration.seconds(1), (Shape) node, Color.RED, Color.DEEPPINK);

            sequentialTransition = new SequentialTransition();
            sequentialTransition.getChildren().addAll(
                    FT1,
                    FT2,
                    FT3,
                    FT4
            );
            sequentialTransition.setCycleCount(Timeline.INDEFINITE);
            sequentialTransition.setInterpolator(Interpolator.LINEAR);
            sequentialTransition.play();
        }
    }


}
