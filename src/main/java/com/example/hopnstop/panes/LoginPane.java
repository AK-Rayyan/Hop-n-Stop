package com.example.hopnstop.panes;

import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.UserData;
import com.example.hopnstop.scenes.IntroScene;
import javafx.scene.layout.Background;
import javafx.scene.paint.Color;

import java.io.BufferedReader;
import java.io.FileReader;

public class LoginPane extends UserData {

    public LoginPane() {
        super("Login");
        this.setBackground(Background.fill(Color.LIGHTSKYBLUE));


        primaryButton.setOnAction(e -> {
            if (validateFields()) {
                try (BufferedReader reader = new BufferedReader(new FileReader("UserData.txt"))) {
                    String line;
                    boolean userFound = false;

                    while ((line = reader.readLine()) != null) {
                        line = line.replace("[", "").replace("]", "");
                        String[] userData = line.split(", ");

                        if (userData.length >= 4) {
                            String storedGmail = userData[2].trim();
                            String storedPassword = userData[3].trim();

                            if (storedGmail.equals(gmailField.getText().trim()) && storedPassword.equals(passwordField.getText().trim())) {
                                userFound = true;
                                break;

                            }
                        }
                    }

                    if (userFound) {
                        clearFields();
                        showAlert("Login successful!");
                        Main_Menu.mainStage.setScene(new IntroScene());
                    } else {
                        showAlert("ERROR: Invalid Gmail or Password.");
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    showAlert("An error occurred while logging in.");
                }
            }
        });
    }
}
