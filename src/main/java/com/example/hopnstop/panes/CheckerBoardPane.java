package com.example.hopnstop.panes;

import com.example.hopnstop.BlackPiece;
import com.example.hopnstop.DarkSquares;
import com.example.hopnstop.RedPiece;
import com.example.hopnstop.Sound_Effects;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.util.ArrayList;

import static com.example.hopnstop.Sound_Effects.*;

public class CheckerBoardPane extends BorderPane {

    private static final StackPane board = new StackPane();
    private static final GridPane pane = new GridPane();
    private static final VBox vbox = new VBox();
    public static int redCaptureCount = 0;
    public static int blackCaptureCount = 0;

    private static ArrayList<DarkSquares> darkSquares = new ArrayList<>();
    private static ArrayList<BlackPiece> blackPieces = new ArrayList<>();
    private static ArrayList<RedPiece> redPieces = new ArrayList<>();

    private static final Image kingRedStone = new Image("KingRedStone.png");
    private static final Image redStone = new Image("RedStone.png");
    private static final Image kingBlackStone = new Image("KingBlackStone.png");
    private static final Image blackStone = new Image("BlackStone.png");


    public static ImageView bSelected = null;
    public static ImageView rSelected = null;
    public static String turnCount = "black";

    public static EndPane endPane = new EndPane();


    static {
        endPane.setVisible(false);
        endPane.setMaxSize(400, 300);
    }

    public static void reset() {

        blackCaptureCount = 0;
        redCaptureCount = 0;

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

        bSelected = null;
        rSelected = null;

        endPane.setVisible(false);
        turnCount = "black";

        initializePieces();

    }

    // Method to rotate the board based on the turn
    private void rotateBoard() {
        double targetAngle;

        if (turnCount.equals("red")) {
            targetAngle = 180;
        } else {
            targetAngle = 0;
        }

        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(0.5), board);
        rotateTransition.setToAngle(targetAngle);
        rotateTransition.play();
    }

    public static void initializePieces() {

        // Pieces
        // Loop to create and position pieces for (Red)
        for (int row = 0; row < 3; row++) { // Rows for Player 1 pieces (top 3 rows)
            for (int col = 0; col < 8; col++) {
                // Only place pieces on dark squares
                if ((row + col) % 2 != 0) {
                    RedPiece rpcClass = new RedPiece(col, row);
                    redPieces.add(rpcClass);
                    pane.add(rpcClass.getCir(), col, row);

                    for (DarkSquares square : darkSquares) {
                        if (square.getX() == col && square.getY() == row) {
                            square.setRedOccupied(true); // Mark as occupied when adding a piece
                        }
                    }
                }
            }
        }

        // Loop to create and position pieces for (Black)
        for (int row = 5; row < 8; row++) { // Rows for Player 2 pieces (bottom 3 rows)
            for (int col = 0; col < 8; col++) {
                // Only place pieces on dark squares
                if ((row + col) % 2 != 0) {
                    BlackPiece bpcClass = new BlackPiece(col, row);
                    blackPieces.add(bpcClass);
                    pane.add(bpcClass.getCir(), col, row);

                    for (DarkSquares square : darkSquares) {
                        if (square.getX() == col && square.getY() == row) {
                            square.setBlackOccupied(true); // Mark as occupied when adding a piece
                        }
                    }
                }
            }
        }

    }

//    public static void EndTimer() {
//        Sound_Effects.play(cheer);
//        endPane.setVisible(true);
//        turnCount = "";
//    }

    // Animate the piece movement using the current position and the target position
    private void animatePieceMovement(ImageView piece, double col, double row) {
        double currentX = piece.getLayoutX();
        double currentY = piece.getLayoutY();

        // Target position directly based on row and column
        double targetX = col + 6;
        double targetY = row + 9;

        TranslateTransition transition = new TranslateTransition(Duration.seconds(0.1), piece);
        transition.setToX(targetX - currentX);
        transition.setToY(targetY - currentY);

        transition.play();
    }

    public CheckerBoardPane() {

        this.setPadding(new Insets(0));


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
        pane.setPrefSize(540, 540);
        pane.setAlignment(Pos.CENTER);


        // Squares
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

                                        // If the PLayer wants to move the Black King 1 square backwards
                                        if (bpc.isKing() && bpc.getY() == sqClass.getY() - 1) {

                                            // Reset the occupied flag for the old square
                                            for (DarkSquares oldSq : darkSquares) {
                                                if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                    oldSq.setBlackOccupied(false);
                                                    break;
                                                }
                                            }

                                            animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                            turnCount = "red";
                                            rotateBoard();
                                            sqClass.setBlackOccupied(true);
                                            Sound_Effects.play(pieceMove);

                                            bpc.setX(finalColumn);
                                            bpc.setY(finalRow);
                                            bpc.setCir(kingBlackStone);
                                        }

                                        // If the Player wants to move the black piece 1 square forwards
                                        else if (bpc.getY() == sqClass.getY() + 1) {

                                            // Reset the occupied flag for the old square
                                            for (DarkSquares oldSq : darkSquares) {
                                                if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                    oldSq.setBlackOccupied(false);
                                                    break;
                                                }
                                            }


                                            animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                            turnCount = "red";
                                            rotateBoard();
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

                                                    // Reset the occupied flag for the old square
                                                    for (DarkSquares oldSq : darkSquares) {
                                                        if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                            oldSq.setBlackOccupied(false);
                                                            break;
                                                        }
                                                    }

                                                    // Move the piece
                                                    animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                                    turnCount = "red";
                                                    rotateBoard();
                                                    sqClass.setBlackOccupied(true);

                                                    bpc.setX(finalColumn);
                                                    bpc.setY(finalRow);
                                                    Sound_Effects.play(pieceMove);

                                                    // If Black reaches row 0, make it a king
                                                    if (bpc.getY() == 0 && !bpc.isKing()) {
                                                        bpc.setCir(kingBlackStone);
                                                        bpc.setKing(true);
                                                        Sound_Effects.play(kingConvert);
                                                    } else {
                                                        bpc.setCir(blackStone);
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
                                                        PlayPane.setBlackCaptures(blackCaptureCount);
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

                                                    // Reset the occupied flag for the old square
                                                    for (DarkSquares oldSq : darkSquares) {
                                                        if (oldSq.getX() == bpc.getX() && oldSq.getY() == bpc.getY()) {
                                                            oldSq.setBlackOccupied(false);
                                                            break;
                                                        }
                                                    }

                                                    // Move the piece
                                                    animatePieceMovement(bSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                                    turnCount = "red";
                                                    rotateBoard();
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
                                                        PlayPane.setBlackCaptures(blackCaptureCount);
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


                            // Moving Red Piece
                        } else if (rSelected != null) {

                            if ((!sqClass.isRedOccupied()) && (!sqClass.isBlackOccupied())) {
                                for (RedPiece rpc : redPieces) {
                                    if (rpc.getCir() == rSelected) {

                                        // If the Player wants to move 1 square backwards
                                        if (rpc.isKing() && rpc.getY() == sqClass.getY() + 1) {

                                            // Reset the occupied flag for the old square
                                            for (DarkSquares oldSq : darkSquares) {
                                                if (oldSq.getX() == rpc.getX() && oldSq.getY() == rpc.getY()) {
                                                    oldSq.setRedOccupied(false);
                                                    break;
                                                }
                                            }

                                            animatePieceMovement(rSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                            turnCount = "black";
                                            rotateBoard();
                                            sqClass.setRedOccupied(true);

                                            rpc.setX(finalColumn);
                                            rpc.setY(finalRow);
                                            rpc.setCir(kingRedStone);
                                            Sound_Effects.play(pieceMove);
                                        }

                                        // If Player wants to move one square forwards
                                        if (rpc.getY() == sqClass.getY() - 1) {

                                            // Reset the occupied flag for the old square
                                            for (DarkSquares oldSq : darkSquares) {
                                                if (oldSq.getX() == rpc.getX() && oldSq.getY() == rpc.getY()) {
                                                    oldSq.setRedOccupied(false);
                                                    break;
                                                }
                                            }

                                            animatePieceMovement(rSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                            turnCount = "black";
                                            rotateBoard();
                                            sqClass.setRedOccupied(true);

                                            rpc.setX(finalColumn);
                                            rpc.setY(finalRow);
                                            Sound_Effects.play(pieceMove);

                                            if (rpc.getY() == 7 && !rpc.isKing()) {
                                                rpc.setCir(kingRedStone);
                                                rpc.setKing(true);
                                                Sound_Effects.play(kingConvert);
                                            } else {
                                                rpc.setCir(redStone);
                                            }
                                        }


                                        // If Player wants to capture a piece backward
                                        if (rpc.isKing() && rpc.getY() == sqClass.getY() + 2) {
                                            int middleX = (rpc.getX() + sqClass.getX()) / 2;
                                            int middleY = (rpc.getY() + sqClass.getY()) / 2;

                                            for (DarkSquares dsq : darkSquares) {
                                                if (dsq.getX() == middleX && dsq.getY() == middleY && dsq.isBlackOccupied()) {

                                                    // Reset the occupied flag for the old square
                                                    for (DarkSquares oldSq : darkSquares) {
                                                        if (oldSq.getX() == rpc.getX() && oldSq.getY() == rpc.getY()) {
                                                            oldSq.setRedOccupied(false);
                                                            break;
                                                        }
                                                    }

                                                    // Move the piece
                                                    animatePieceMovement(rSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                                    turnCount = "black";
                                                    rotateBoard();
                                                    sqClass.setRedOccupied(true);

                                                    rpc.setX(finalColumn);
                                                    rpc.setY(finalRow);
                                                    Sound_Effects.play(pieceMove);

                                                    // Find and remove the captured piece
                                                    BlackPiece pieceToRemove = null;
                                                    for (BlackPiece bpc : blackPieces) {
                                                        if (bpc.getX() == middleX && bpc.getY() == middleY) {
                                                            pieceToRemove = bpc;
                                                            break;
                                                        }
                                                    }

                                                    if (pieceToRemove != null) {
                                                        pane.getChildren().remove(pieceToRemove.getCir());
                                                        blackPieces.remove(pieceToRemove);
                                                        dsq.setBlackOccupied(false); // Reset the occupied flag
                                                        redCaptureCount++;
                                                        PlayPane.setRedCaptures(redCaptureCount);
                                                    }

                                                    Sound_Effects.play(capture);
                                                    break; // Exit loop once a piece is captured
                                                }
                                            }
                                        }

                                        // If Player wants to capture a piece forward
                                        if (rpc.getY() == sqClass.getY() - 2) {
                                            int middleX = (rpc.getX() + sqClass.getX()) / 2;
                                            int middleY = (rpc.getY() + sqClass.getY()) / 2;

                                            // Check if the middle square contains a black piece
                                            for (DarkSquares dsq : darkSquares) {
                                                if (dsq.getX() == middleX && dsq.getY() == middleY && dsq.isBlackOccupied()) {

                                                    // Reset the occupied flag for the old square
                                                    for (DarkSquares oldSq : darkSquares) {
                                                        if (oldSq.getX() == rpc.getX() && oldSq.getY() == rpc.getY()) {
                                                            oldSq.setRedOccupied(false);
                                                            break;
                                                        }
                                                    }

                                                    // Move the piece
                                                    animatePieceMovement(rSelected, sqClass.getSq().getLayoutX(), sqClass.getSq().getLayoutY());
                                                    turnCount = "black";
                                                    rotateBoard();
                                                    sqClass.setRedOccupied(true);

                                                    rpc.setX(finalColumn);
                                                    rpc.setY(finalRow);
                                                    Sound_Effects.play(pieceMove);

                                                    // If the piece reaches the last row, crown it as a king
                                                    if (rpc.getY() == 7 && !rpc.isKing()) {
                                                        rpc.setCir(kingRedStone);
                                                        rpc.setKing(true);
                                                        Sound_Effects.play(kingConvert);
                                                    } else {
                                                        rpc.setCir(redStone);
                                                    }

                                                    // Find and remove the captured black piece
                                                    BlackPiece pieceToRemove = null;
                                                    for (BlackPiece bpc : blackPieces) {
                                                        if (bpc.getX() == middleX && bpc.getY() == middleY) {
                                                            pieceToRemove = bpc;
                                                            break;
                                                        }
                                                    }

                                                    if (pieceToRemove != null) {
                                                        pane.getChildren().remove(pieceToRemove.getCir());
                                                        blackPieces.remove(pieceToRemove);
                                                        dsq.setBlackOccupied(false); // Reset the occupied flag
                                                        redCaptureCount++;
                                                        PlayPane.setRedCaptures(redCaptureCount);
                                                    }

                                                    Sound_Effects.play(capture);
                                                    break; // Exit the loop once a piece is captured
                                                }
                                            }
                                        }


                                    }
                                }
                            }
                            for (RedPiece rpc : redPieces) {
                                if (rpc.getCir() == rSelected) {
                                    if(rpc.isKing()) {
                                        rpc.setCir(kingRedStone);
                                    } else {
                                        rpc.setCir(redStone);
                                    }
                                }
                            }
                            rSelected = null;

                        } else {
                            System.out.println("X: " + sqClass.getX() + "  ||  Y: " + sqClass.getY() + "\nOccupied Red: " + sqClass.isRedOccupied() + "\nOccupied Black: " + sqClass.isBlackOccupied());
                        }

                        if (redCaptureCount == 12) {

                            endPane.winner.setText("Red Wins!!!");
                            endPane.subText.setText("Well Played Red!!! Better Luck Next time Black!!!");
                            TimerPane.time.stop();

                            PauseTransition pause = new PauseTransition(Duration.millis(300));

                            pause.setOnFinished(event -> {
                                // Play the cheer sound effect after 1 second
                                Sound_Effects.play(cheer);

                                // Show the end pane and reset the turn count
                                endPane.setVisible(true);
                                turnCount = "";
                            });

                            // Start the pause transition
                            pause.play();
                        } else if (blackCaptureCount == 12) {

                            endPane.winner.setText("Black Wins!!!");
                            endPane.subText.setText("Well Played Black!!! Better Luck Next time Red!!!");
                            TimerPane.time.stop();

                            PauseTransition pause = new PauseTransition(Duration.millis(300));

                            pause.setOnFinished(event -> {
                                // Play the cheer sound effect after 1 second
                                Sound_Effects.play(cheer);

                                // Show the end pane and reset the turn count
                                endPane.setVisible(true);
                                turnCount = "";
                            });

                            // Start the pause transition
                            pause.play();
                        }
                    });
                }
            }
        }


        initializePieces();


        // Panes
        pane.setAlignment(Pos.CENTER);
        board.getChildren().add(pane);
        vbox.getChildren().addAll(board);

        StackPane stackPane = new StackPane(board, endPane);
        this.setCenter(stackPane);
    }

    public static ArrayList<BlackPiece> getBlackPieces() {
        return blackPieces;
    }

    public static ArrayList<RedPiece> getRedPieces() {
        return redPieces;
    }
}
