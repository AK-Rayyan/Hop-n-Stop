package com.example.hopnstop.scenes;

import com.example.hopnstop.Const;
import com.example.hopnstop.panes.PlayPane;
import com.example.hopnstop.panes.TutorialPane;
import javafx.scene.Scene;

public class TutorialScene extends Scene {

    public TutorialScene() {
        super(new TutorialPane(), Const.SCREEN_WIDTH, Const.SCREEN_HEIGHT);
    }
}
