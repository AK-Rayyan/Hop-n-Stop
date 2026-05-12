package com.example.hopnstop.scenes;


import com.example.hopnstop.Const;
import com.example.hopnstop.panes.PlayPane;
import javafx.scene.Scene;

public class PlayScene extends Scene {

    public PlayScene() {
        super(new PlayPane(), Const.SCREEN_WIDTH, Const.SCREEN_HEIGHT);
    }

}
