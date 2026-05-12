package com.example.hopnstop.scenes;


import com.example.hopnstop.Const;
import com.example.hopnstop.panes.IntroPane;
import javafx.scene.Scene;

public class IntroScene extends Scene {

    public IntroScene() {
        // = new Scene(root, width, height)
        super(new IntroPane(), Const.SCREEN_WIDTH, Const.SCREEN_HEIGHT);

    }
}