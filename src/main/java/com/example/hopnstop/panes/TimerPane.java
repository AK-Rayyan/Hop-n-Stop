package com.example.hopnstop.panes;

import com.example.hopnstop.Sound_Effects;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;

import static com.example.hopnstop.Sound_Effects.cheer;

public class TimerPane extends HBox {

    public static Text timer = new Text();
    public static Timeline time = new Timeline();
    private static final Text end = new Text("Oops!!! You took too long... Better luck next time");
    public static int seconds = 0;
    public static int minutes = 10;

//    public void reset() {
//        time.stop();
//        seconds = 0;
//        minutes = 10;
//        time.play();
//    }

    public TimerPane() {
        // Timer
        timer.setText(String.format("  %02d:%02d", minutes, seconds));
        timer.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
        timer.setFill(Color.WHITE);

        end.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 20));
        end.setFill(Color.WHITE);
        end.setVisible(false);

        time.getKeyFrames().add(new KeyFrame(Duration.seconds(1), e -> {
            seconds--;

//            minutes == 0 && seconds == -1
            if (minutes == 0 && seconds == -1) {

                if (CheckerBoardPane.redCaptureCount > CheckerBoardPane.blackCaptureCount) {
                    CheckerBoardPane.endPane.winner.setText("Red Wins!!!");
                    CheckerBoardPane.endPane.subText.setText("Well Played Red!!! Better Luck Next time Black!!!");
                    TimerPane.time.stop();

                    PauseTransition pause = new PauseTransition(Duration.millis(300));

                    pause.setOnFinished(event -> {
                        // Play the cheer sound effect after 1 second
                        Sound_Effects.play(cheer);
                    });

                    // Start the pause transition
                    pause.play();
                }

                else if (CheckerBoardPane.redCaptureCount < CheckerBoardPane.blackCaptureCount) {
                    CheckerBoardPane.endPane.winner.setText("Black Wins!!!");
                    CheckerBoardPane.endPane.subText.setText("Well Played Black!!! Better Luck Next time Red!!!");
                    TimerPane.time.stop();

                    PauseTransition pause = new PauseTransition(Duration.millis(300));

                    pause.setOnFinished(event -> {
                        // Play the cheer sound effect after 1 second
                        Sound_Effects.play(cheer);
                    });

                    // Start the pause transition
                    pause.play();
                } else {
                    Sound_Effects.play(cheer);
                }

                seconds++;
                CheckerBoardPane.endPane.setVisible(true);
                CheckerBoardPane.turnCount = "";
                time.stop();


            }

            else if (seconds == -1) {
                seconds = 59;
                minutes--;
            }

            timer.setText(String.format("  %02d:%02d", minutes, seconds));
        }));
        time.setCycleCount(Timeline.INDEFINITE);
        time.play();

        this.setPrefSize(0.1,0.1);
        this.getChildren().addAll(timer, end);
        this.setSpacing(20);
    }
}
