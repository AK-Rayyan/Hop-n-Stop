package com.example.hopnstop.panes;

import com.example.hopnstop.BlackPiece;
import com.example.hopnstop.DarkSquares;
import com.example.hopnstop.RedPiece;
import com.example.hopnstop.Sound_Effects;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.util.ArrayList;

import static com.example.hopnstop.Sound_Effects.*;

public class TutorialBoard extends BorderPane {

    private static final GridPane pane = new GridPane();
    private static final VBox vbox = new VBox();
    private static final Label instructionLabel = new Label();
    private static int step = 1;

    private static ArrayList<DarkSquares> darkSquares = new ArrayList<>();
    private static ArrayList<BlackPiece> blackPieces = new ArrayList<>();
    private static ArrayList<RedPiece> redPieces = new ArrayList<>();

    private static final Image kingBlackStone = new Image("KingBlackStone.png");
    private static final Image blackStone = new Image("BlackStone.png");

    private static int blackCaptureCount = 0;
    public static ImageView bSelected = null;
    public static String turnCount = "black";


    public void reset() {

        step = 1;
        blackCaptureCount = 0;
        bSelected = null;
        turnCount = "black";
        instructionLabel.setText("Step 1: Move the black piece diagonally right-forward to an empty square.");

        for (DarkSquares dsq : darkSquares) {
            dsq.setRedOccupied(false);
            dsq.setBlackOccupied(false);
        }

        for (BlackPiece bpc : blackPieces) {
            pane.getChildren().remove(bpc.getCir());
        }

        for (RedPiece rpc : redPieces) {
            pane.getChildren().remove(rpc.getCir());
        }

        blackPieces.clear();
        redPieces.clear();

        initializePieces();
    }

    private void initializePieces() {
        // Add pieces for the tutorial
        // Add a black piece at (3, 4)
        BlackPiece blackPiece = new BlackPiece(3, 4);
        blackPieces.add(blackPiece);
        pane.add(blackPiece.getCir(), 3, 4);

        // Add a red piece at (6, 1)
        RedPiece redPiece = new RedPiece(6, 1);
        redPieces.add(redPiece);
        pane.add(redPiece.getCir(), 6, 1);

        // Add another red piece at (3, 0)
        RedPiece redPiece2 = new RedPiece(3, 0);
        redPieces.add(redPiece2);
        pane.add(redPiece2.getCir(), 3, 0);

        // Add another red piece at (3, 0)
        RedPiece redPiece3 = new RedPiece(1, 0);
        redPieces.add(redPiece3);
        pane.add(redPiece3.getCir(), 1, 0);

        for (DarkSquares square : darkSquares) {

            if (square.getX() == 3 && square.getY() == 4) {
                square.setBlackOccupied(true); // Mark as occupied when adding a piece
            }

            if (square.getX() == 6 && square.getY() == 1) {
                square.setRedOccupied(true); // Mark as occupied when adding a piece
            }

            if (square.getX() == 3 && square.getY() == 0) {
                square.setRedOccupied(true); // Mark as occupied when adding a piece
            }

            if (square.getX() == 1 && square.getY() == 0) {
                square.setRedOccupied(true); // Mark as occupied when adding a piece
            }
        }
    }


    // Animate the piece movement using the current position and the target position
    private void animatePieceMovement(ImageView piece, double col, double row) {
        double currentX = piece.getLayoutX();
        double currentY = piece.getLayoutY();

        // Target position directly based on row and column
        double targetX = col + 6;
        double targetY = row + 9;

        TranslateTransition transition = new TranslateTransition(Duration.seconds(0.25), piece);
        transition.setToX(targetX - currentX);
        transition.setToY(targetY - currentY);

        transition.play();
    }

    public TutorialBoard() {
        this.setPadding(new Insets(20));


        // Board
        Image backgroundImage = new Image("board.png");
        BackgroundImage background = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true)
        );
        pane.setBackground(new Background(background));
        pane.setPrefSize(555, 555);
        pane.setAlignment(Pos.CENTER);

        // Initialize the board
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                if ((row + column) % 2 == 0) {
                    Rectangle sq = new Rectangle(60, 60);
                    sq.setFill(Color.TRANSPARENT);
                    pane.add(sq, column, row);
                } else {
                    DarkSquares sqClass = new DarkSquares(column, row);
                    darkSquares.add(sqClass);
                    pane.add(sqClass.getSq(), column, row);

                    int finalColumn = column;
                    int finalRow = row;

                    // Code to move pieces
                    sqClass.getSq().setOnMouseClicked(e -> {

                        // Moving Black Piece
                        if (bSelected != null) {

                            if ((!sqClass.isRedOccupied()) && (!sqClass.isBlackOccupied())) {
                                for (BlackPiece bpc : blackPieces) {
                                    if (bpc.getCir() == bSelected) {


                                        // If the Player wants to move the black piece 1 square forwards
                                        if (bpc.getY() == sqClass.getY() + 1 && ((sqClass.getX() == 4 && sqClass.getY() == 3) || (sqClass.getX() == 5 && sqClass.getY() == 0))) {

                                            nextStep();

                                            // Reset the occupied flag for the old square
                                            for (DarkSquares oldSq : darkSquares) {
                                                if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                    oldSq.setBlackOccupied(false);
                                                    break;
                                                }
                                            }

                                            animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                            sqClass.setBlackOccupied(true);

                                            bpc.setX(finalColumn);
                                            bpc.setY(finalRow);
                                            Sound_Effects.play(pieceMove);

                                            if (bpc.getY() == 0 && !bpc.isKing()) {
                                                bpc.setCir(kingBlackStone);
                                                bpc.setKing(true);
                                                Sound_Effects.play(kingConvert);
                                            } else {
                                                bpc.setCir(blackStone);
                                            }
                                        }


                                        // If Black Piece wants to capture a Red Piece forward
                                        if (bpc.getY() == sqClass.getY() + 2) {
                                            int middleX = (bpc.getX() + sqClass.getX()) / 2;
                                            int middleY = (bpc.getY() + sqClass.getY()) / 2;

                                            // Check if the middle square contains a red piece
                                            for (DarkSquares dsq : darkSquares) {
                                                if (dsq.getX() == middleX && dsq.getY() == middleY && dsq.isRedOccupied()) {

                                                    // Step 2 complete
                                                    if (sqClass.getX() == 6 && sqClass.getY() == 1) {
                                                        nextStep();
                                                    }

                                                    // Reset the occupied flag for the old square
                                                    for (DarkSquares oldSq : darkSquares) {
                                                        if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                            oldSq.setBlackOccupied(false);
                                                            break;
                                                        }
                                                    }

                                                    // Move the piece
                                                    animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                                    sqClass.setBlackOccupied(true);

                                                    bpc.setX(finalColumn);
                                                    bpc.setY(finalRow);
                                                    Sound_Effects.play(pieceMove);

                                                    // If Black reaches row 0, make it a king
                                                    if (bpc.getY() == 0 && !bpc.isKing()) {
                                                        bpc.setCir(kingBlackStone);
                                                        bpc.setKing(true);
                                                    }

                                                    // Find and remove the captured red piece
                                                    RedPiece pieceToRemove = null;
                                                    for (RedPiece rpc : redPieces) {
                                                        if (rpc.getX() == middleX && rpc.getY() == middleY) {
                                                            pieceToRemove = rpc;
                                                            break;
                                                        }
                                                    }

                                                    if (pieceToRemove != null) {
                                                        pane.getChildren().remove(pieceToRemove.getCir());
                                                        redPieces.remove(pieceToRemove);
                                                        dsq.setRedOccupied(false); // Reset the occupied flag
                                                        blackCaptureCount++;
                                                        TutorialPane.setBlackCaptures(blackCaptureCount);
                                                    }

                                                    Sound_Effects.play(capture);
                                                    break; // Exit loop once a piece is captured
                                                }
                                            }
                                        }

                                        // If Black King wants to capture a Red Piece backward
                                        if (bpc.isKing() && bpc.getY() == sqClass.getY() - 2) {
                                            int middleX = (bpc.getX() + sqClass.getX()) / 2;
                                            int middleY = (bpc.getY() + sqClass.getY()) / 2;

                                            // Check if the middle square contains a red piece
                                            for (DarkSquares dsq : darkSquares) {
                                                if (dsq.getX() == middleX && dsq.getY() == middleY && dsq.isRedOccupied()) {

                                                    // Step 4 complete
                                                    if (sqClass.getX() == 3 && sqClass.getY() == 2) {
                                                        nextStep();
                                                    }

                                                    // Reset the occupied flag for the old square
                                                    for (DarkSquares oldSq : darkSquares) {
                                                        if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                            oldSq.setBlackOccupied(false);
                                                            break;
                                                        }
                                                    }

                                                    // Move the piece
                                                    animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                                    sqClass.setBlackOccupied(true);

                                                    bpc.setX(finalColumn);
                                                    bpc.setY(finalRow);
                                                    Sound_Effects.play(pieceMove);

                                                    // Maintain king status
                                                    bpc.setCir(kingBlackStone);

                                                    // Find and remove the captured red piece
                                                    RedPiece pieceToRemove = null;
                                                    for (RedPiece rpc : redPieces) {
                                                        if (rpc.getX() == middleX && rpc.getY() == middleY) {
                                                            pieceToRemove = rpc;
                                                            break;
                                                        }
                                                    }

                                                    if (pieceToRemove != null) {
                                                        pane.getChildren().remove(pieceToRemove.getCir());
                                                        redPieces.remove(pieceToRemove);
                                                        dsq.setRedOccupied(false); // Reset the occupied flag
                                                        blackCaptureCount++;
                                                        TutorialPane.setBlackCaptures(blackCaptureCount);
                                                    }

                                                    Sound_Effects.play(capture);
                                                    break; // Exit loop once a piece is captured
                                                }
                                            }
                                        }

                                    }
                                }
                            }

                            for (BlackPiece bpc : blackPieces) {
                                if (bpc.getCir() == bSelected) {
                                    if(bpc.isKing()) {
                                        bpc.setCir(kingBlackStone);
                                    } else {
                                        bpc.setCir(blackStone);
                                    }
                                }
                            }
                            bSelected = null;
                        } else {
                            System.out.println("X: " + sqClass.getX() + "  ||  Y: " + sqClass.getY() + "\nOccupied Red: " + sqClass.isRedOccupied() + "\nOccupied Black: " + sqClass.isBlackOccupied());
                        }
                    });
                }
            }
        }

        initializePieces();

        // Add instruction label
        instructionLabel.setPadding(new Insets(10));
        instructionLabel.setTextFill(Color.WHITE);
        instructionLabel.setBackground(new Background(new BackgroundFill(
                Color.BLACK,
                new CornerRadii(0),
                new Insets(0)
        )));
        instructionLabel.setText("Step 1: Move the black piece diagonally right-forward to an empty square.");
        vbox.getChildren().add(instructionLabel);


        // Layout
        this.setCenter(pane);
        this.setBottom(vbox);

    }


    private void nextStep() {
        switch (step) {
            case 1:
                // Move red piece to (5, 2)
                redPieces.get(0).setX(5);
                redPieces.get(0).setY(2);
//                pane.getChildren().remove(redPieces.get(0).getCir());
//                pane.add(redPieces.get(0).getCir(), 5, 2);
                animatePieceMovement(redPieces.get(0).getCir(), 344, 155);
                instructionLabel.setText("Step 2: Capture the red piece by jumping over it.");

                for (DarkSquares square : darkSquares) {
                    if (square.getX() == 6 && square.getY() == 1) {
                        square.setRedOccupied(false);
                    }

                    if (square.getX() == 5 && square.getY() == 2) {
                        square.setRedOccupied(true);
                    }
                }

                step++;
                break;
            case 2:
                redPieces.get(2).setX(0);
                redPieces.get(2).setY(1);
                animatePieceMovement(redPieces.get(2).getCir(), 30, 90);
                instructionLabel.setText("Step 3: Move the black piece diagonally left-forward to an empty square.");
                step++;
                break;
            case 3:
                redPieces.get(0).setX(4);
                redPieces.get(0).setY(1);
                animatePieceMovement(redPieces.get(0).getCir(), 280, 90);
                instructionLabel.setText("Step 4: Capture the red piece backwards by jumping over it.");

                for (DarkSquares square : darkSquares) {
                    if (square.getX() == 4 && square.getY() == 1) {
                        square.setRedOccupied(true);
                    }
                }

                step++;
                break;
            case 4:
                Sound_Effects.play(cheer);
                instructionLabel.setText("Step 5: End of Tutorial... Go Play the actual game now!!!");
                TimerPane.time.stop();
                break;
        }
    }

    public static ArrayList<BlackPiece> getBlackPieces() {
        return blackPieces;
    }
    public static ArrayList<RedPiece> getRedPieces() {
        return redPieces;
    }
}