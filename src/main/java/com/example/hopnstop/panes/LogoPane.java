package com.example.hopnstop.panes;

import com.example.hopnstop.scenes.IntroScene;
import javafx.animation.FillTransition;
import javafx.animation.Interpolator;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

import static com.example.hopnstop.Main_Menu.mainStage;


public class LogoPane extends StackPane {
    private static final Text hop = new Text("HOP ");
    private static final Text n = new Text("n");
    private static final Text stop = new Text(" STOP");
    private static final Circle BG_COLOR = new Circle(60, Color.RED);
    private static final StackPane nBox = new StackPane(BG_COLOR, n);
    private static final HBox hBox = new HBox(hop, nBox, stop);

    private static final FillTransition FT1 = new FillTransition(Duration.seconds(1), BG_COLOR, Color.RED, Color.BLUE);
    private static final FillTransition FT2 = new FillTransition(Duration.seconds(1), BG_COLOR, Color.BLUE, Color.GREEN);
    private static final FillTransition FT3 = new FillTransition(Duration.seconds(1), BG_COLOR, Color.GREEN, Color.PURPLE);
    private static final FillTransition FT4 = new FillTransition(Duration.seconds(1), BG_COLOR, Color.PURPLE, Color.RED);
    private static final SequentialTransition sequentialTransition = new SequentialTransition(FT1, FT2, FT3, FT4);

    public LogoPane(){
        nBox.setAlignment(Pos.CENTER);

        hop.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 120));
        hop.setStroke(Color.BLACK);
        hop.setFill(Color.BLACK);
        n.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 120));
        n.setFill(Color.WHITE);

        stop.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, 120));
        stop.setStroke(Color.BLACK);
        stop.setFill(Color.BLACK);

        hBox.setAlignment(Pos.CENTER);

        sequentialTransition.setCycleCount(Timeline.INDEFINITE);
        sequentialTransition.setInterpolator(Interpolator.LINEAR);
        sequentialTransition.play();

        this.getChildren().add(hBox);
        this.setAlignment(Pos.CENTER);

        this.setOnMouseClicked(e->{
            mainStage.setScene(new IntroScene());
        });

    }

    public void setFontSize(double i) {
        hop.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, i));
        n.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, i));
        stop.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, FontPosture.REGULAR, i));

        double r = 0.6 * i;
        BG_COLOR.setRadius(r);
        nBox.setPrefSize(2 * r, 2 * r);
        nBox.setAlignment(Pos.CENTER);
    }

    public void setFill(Color color){
        hop.setStroke(color);
        hop.setFill(color);
        stop.setStroke(color);
        stop.setFill(color);
    }


}
