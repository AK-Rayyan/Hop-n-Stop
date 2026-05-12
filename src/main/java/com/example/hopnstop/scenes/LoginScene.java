package com.example.hopnstop.scenes;

import com.example.hopnstop.Const;
import com.example.hopnstop.panes.LoginPane;
import javafx.scene.Scene;

public class LoginScene extends Scene {
    public LoginScene() {
        super(new LoginPane(), Const.SCREEN_HEIGHT,Const.SCREEN_WIDTH);
    }
}
