package com.example.hopnstop;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class DarkSquares {
    private int x;
    private int y;
    private boolean redOccupied = false;
    private boolean blackOccupied = false;
    private Rectangle sq;

    public DarkSquares(int x, int y) {
        this.x = x;
        this.y = y;

        sq = new Rectangle(60,60);
        sq.setFill(Color.TRANSPARENT);
    }

    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }

    public boolean isBlackOccupied() {
        return blackOccupied;
    }
    public void setBlackOccupied(boolean blackOccupied) {
        this.blackOccupied = blackOccupied;
    }

    public boolean isRedOccupied() {
        return redOccupied;
    }
    public void setRedOccupied(boolean redOccupied) {
        this.redOccupied = redOccupied;
    }

    public Rectangle getSq() {
        return sq;
    }
}
