package com.example.hopnstop;

import com.example.hopnstop.panes.CheckerBoardPane;
import com.example.hopnstop.panes.IntroPane;
import com.example.hopnstop.panes.TutorialBoard;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import static com.example.hopnstop.panes.CheckerBoardPane.turnCount;

public class BlackPiece {
    private int x;
    private int y;
    private boolean isKing = false;
    private ImageView bpc = new ImageView(blackStone);
    private int count = 0;

    private static final Image blackStone = new Image("BlackStone.png");
    private static final Image outlinedBlackStone = new Image("OutlinedBlackStone.png");
    private static final Image kingBlackStone = new Image("KingBlackStone.png");
    private static final Image outlinedKingBlackStone = new Image("OutlinedKingBlackStone.png");

    public BlackPiece(int x, int y) {
        this.x = x;
        this.y = y;

        // Set image
        bpc.setFitWidth(45);
        bpc.setFitHeight(45);

        bpc.setOnMouseClicked(event -> {

            if (IntroPane.isTutorial()) {

                for (BlackPiece bpcs : TutorialBoard.getBlackPieces()) {
                    if (bpcs.getCount() == 1) {

                        if (bpcs.isKing()) {
                            bpcs.setCir(kingBlackStone);
                        } else {
                            bpcs.setCir(blackStone);
                        }

                        bpcs.setCount(0);
                    }
                }

                count = 1;
                TutorialBoard.bSelected = bpc;

                if (isKing) {
                    setCir(outlinedKingBlackStone);
                } else {
                    setCir(outlinedBlackStone);
                }

                System.out.println("Black Piece\nX: " + getX() + "  ||  Y: " + getY() + "\nKing: " + isKing());

            } else {

                if (turnCount.equals("black")) {

                    for (BlackPiece bpcs : CheckerBoardPane.getBlackPieces()) {
                        if (bpcs.getCount() == 1) {

                            if (bpcs.isKing()) {
                                bpcs.setCir(kingBlackStone);
                            } else {
                                bpcs.setCir(blackStone);
                            }

                            bpcs.setCount(0);
                        }
                    }

                    count = 1;
                    CheckerBoardPane.bSelected = bpc;

                    if (isKing) {
                        setCir(outlinedKingBlackStone);
                    } else {
                        setCir(outlinedBlackStone);
                    }

                    System.out.println("Black Piece\nX: " + getX() + "  ||  Y: " + getY() + "\nKing: " + isKing());
                }

            }
        });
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

    public boolean isKing() {
        return isKing;
    }
    public void setKing(boolean king) {
        isKing = king;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public ImageView getCir() {
        return bpc;
    }
    public void setCir(Image image) {
        this.bpc.setImage(image);
    }
}
