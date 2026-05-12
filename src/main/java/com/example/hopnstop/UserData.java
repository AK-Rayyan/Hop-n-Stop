package com.example.hopnstop;

import com.example.hopnstop.panes.LogoPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;


public class UserData extends BorderPane {
    private static final LogoPane logo = new LogoPane();
    private static final Rectangle sq = createStyledRectangle();
    protected static final GridPane form = new GridPane();
    private static final StackPane infoBox = new StackPane(sq, form);
    private static final VBox root = new VBox(logo, infoBox);


    protected TextField gmailField = new TextField();
    protected TextField passwordField = new TextField();

    protected static final Text text = new Text();

    protected Button primaryButton;
    protected Button resetButton;

    public UserData(String primaryButtonText) {

        logo.setFontSize(50);

        form.setAlignment(Pos.CENTER);
        form.setVgap(15);
        form.setPrefSize(300, 300);


        form.add(createInputField("Gmail\t ", gmailField), 0, 2);
        form.add(createInputField("Password  ", passwordField), 0, 3);

        primaryButton = createStyledButton(primaryButtonText);
        resetButton = createStyledButton("Reset");

        HBox buttons = new HBox(50, primaryButton, resetButton);
        buttons.setPadding(new Insets(20, 0, 0, 0));
        buttons.setAlignment(Pos.CENTER);
        form.add(buttons, 0, 5);

        resetButton.setOnMouseClicked(e->clearFields());

        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        this.setCenter(root);
    }

    private static Rectangle createStyledRectangle() {
        Rectangle rect = new Rectangle(300, 300);
        rect.setFill(Color.LIGHTGRAY);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(3);
        rect.setArcWidth(30);
        rect.setArcHeight(30);
        return rect;
    }

    protected static HBox createInputField(String labelText, TextField textField) {
        Text label = new Text(labelText);
        label.setFont(Font.font("Thoma", 20));
        label.setFill(Color.BLACK);
        return new HBox(10, label, textField);
    }

    public static Button createStyledButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font("Thoma", 15));
        button.setBackground(Background.fill(Color.DARKRED));
        button.setBorder(Border.stroke(Color.DARKRED));
        button.setTextFill(Color.WHITE);
        button.setPadding(new Insets(5));
        return button;
    }

    protected void clearFields(){
        gmailField.clear();
        passwordField.clear();
        text.setVisible(false);
    }

    protected boolean validateFields() {
        if (gmailField.getText().trim().isEmpty() || passwordField.getText().trim().isEmpty()) {
            showAlert("\nERROR: All fields must be filled in.");
            return false;
        }

        if (!gmailField.getText().contains("@gmail") || !gmailField.getText().contains(".com")) {
            showAlert("\nERROR: Please enter a valid Gmail address.");
            return false;
        }

        return true;
    }

    protected void showAlert(String message) {
        text.setVisible(true);
        text.setText(message);
        text.setFont(Font.font("Arial", 10));
        text.setFill(Color.RED);
        form.add(text, 0,4,2,1);
    }
}