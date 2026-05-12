package com.example.hopnstop;

import com.example.hopnstop.panes.CheckerBoardPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import static com.example.hopnstop.panes.CheckerBoardPane.turnCount;

public class RedPiece {
    private int x;
    private int y;
    private boolean isKing = false;
    private ImageView rpc = new ImageView(redStone);
    private int count = 0;

    private static final Image redStone = new Image("RedStone.png");
    private static final Image outlinedRedStone = new Image("OutlinedRedStone.png");
    private static final Image kingRedStone = new Image("KingRedStone.png");
    private static final Image outlinedKingRedStone = new Image("OutlinedKingRedStone.png");

    public RedPiece(int x, int y) {
        this.x = x;
        this.y = y;

        // Set image
        rpc.setFitWidth(45);
        rpc.setFitHeight(45);

        // Click event for selection
        rpc.setOnMouseClicked(event -> {
            if (turnCount.equals("red")) {

                for (RedPiece rpcs : CheckerBoardPane.getRedPieces()) {
                    if (rpcs.getCount() == 1) {

                        if (rpcs.isKing()) {
                            rpcs.setCir(kingRedStone);
                        } else {
                            rpcs.setCir(redStone);
                        }

                        rpcs.setCount(0);
                    }
                }

                count = 1;
                CheckerBoardPane.rSelected = rpc;

                if (isKing) {
                    setCir(outlinedKingRedStone);
                } else {
                    setCir(outlinedRedStone);
                }

                System.out.println("Red Piece\nX: " + getX() + "  ||  Y: " + getY() + "\nKing: " + isKing());
            }
//
//                if (count == 1) {
//
//                    if (isKing) {
//                        setCir(kingRedStone);
//                    } else {
//                        setCir(redStoneImage);
//                    }
//                    count = 0;
//                    CheckerBoardPane.rSelected = null;
//                } else {
//                    setCir(outlinedRedStoneImage);
//                }
//            } else {
//                count = 0;
//            }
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
        return rpc;
    }
    public void setCir(Image image) {
        this.rpc.setImage(image);
    }
}