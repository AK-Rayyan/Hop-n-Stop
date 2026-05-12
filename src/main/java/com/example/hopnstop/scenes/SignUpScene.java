package com.example.hopnstop.scenes;

import com.example.hopnstop.Const;
import com.example.hopnstop.panes.SignUpPane;
import javafx.scene.Scene;

public class SignUpScene extends Scene {
    public SignUpScene() {
        super(new SignUpPane(), Const.SCREEN_HEIGHT, Const.SCREEN_WIDTH);
    }
}
