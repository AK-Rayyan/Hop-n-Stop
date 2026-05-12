package com.example.hopnstop;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;


public class Sound_Effects {

    public static String click = new File("Music/ButtonClick.mp4").toURI().toString();
    public static String cheer = new File("Music/Cheer.mp3").toURI().toString();
    public static String capture = new File("Music/CaptureJump.mp3").toURI().toString();
    public static String kingConvert = new File("Music/Dun Dun Dun.mp3").toURI().toString();
    public static String pieceMove = new File("Music/PieceMove.mp3").toURI().toString();

    private static boolean stopped = false;
    private static MediaPlayer mediaPlayer;


    public static void play(String effect) {
        if (!stopped) {
            Media media = new Media(effect);
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();
        }
    }

    public static void resume() {
        stopped = false;
    }

    public static void stop() {
        stopped = true;
        mediaPlayer.stop();
    }


}
