package com.example.hopnstop.scenes;

import com.example.hopnstop.Const;
import com.example.hopnstop.panes.CreditPane;
import javafx.scene.Scene;

public class CreditScene extends Scene {

    public CreditScene() {
        super(new CreditPane(), Const.SCREEN_WIDTH, Const.SCREEN_HEIGHT);
    }
}
