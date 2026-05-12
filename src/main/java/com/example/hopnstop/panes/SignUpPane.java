package com.example.hopnstop.panes;

import com.example.hopnstop.Main_Menu;
import com.example.hopnstop.UserData;
import com.example.hopnstop.scenes.IntroScene;
import com.example.hopnstop.scenes.PlayScene;
import javafx.scene.control.TextField;

import java.io.*;

public class SignUpPane extends UserData {
    private static final TextField fNameField = new TextField();
    private static final TextField lNameField = new TextField();

    public SignUpPane() {
        super("Sign Up");

        form.add(createInputField("First Name", fNameField), 0, 0);
        form.add(createInputField("Last Name", lNameField), 0, 1);

        primaryButton.setOnMouseClicked(e -> {
            if (validateFields()) {
                boolean userExists = false;

                try{
                    BufferedReader reader = new BufferedReader(new FileReader("UserData.txt"));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        line = line.replace("[", "").replace("]", "");
                        String[] userData = line.split(", ");
                        if (userData.length >= 4 && userData[2].trim().equals(gmailField.getText().trim())) {
                            userExists = true;
                            break;
                        }
                    }
                } catch (IOException exception) {
                    exception.printStackTrace();
                }

                if (userExists) {
                    showAlert("ERROR: An account already exists with that Gmail.");
                } else {
                    try (BufferedWriter out = new BufferedWriter(new FileWriter("UserData.txt", true))) {
                        out.write("\n[" + fNameField.getText().toLowerCase().trim() + ", " +
                                lNameField.getText().toLowerCase().trim() + ", " +
                                gmailField.getText().trim() + ", " +
                                passwordField.getText().trim() + "]\n");

                    } catch (IOException exception) {
                        exception.printStackTrace();
                        showAlert("ERROR: Could not save user data.");
                    }
                    clearFields();
                    fNameField.clear();
                    lNameField.clear();

                    Main_Menu.mainStage.setScene(new IntroScene());
                }
            }
        });
    }
}
