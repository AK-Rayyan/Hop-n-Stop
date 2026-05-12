package com.example.hopnstop;

import com.example.hopnstop.scenes.IntroScene;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Main_Menu extends Application {

    public static String pane = "";
    public static IntroScene game = new IntroScene();
    public static Stage mainStage;

    @Override
    public void start(Stage stage) throws IOException {

        Background_Music.play();
        // Making stage globally accessible
        mainStage = stage;

        mainStage.setTitle("Hop 'n' Stop");
        mainStage.setScene(game);
        mainStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}