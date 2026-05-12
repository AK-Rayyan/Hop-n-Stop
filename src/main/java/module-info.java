module com.example.hopnstop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.media;


    opens com.example.hopnstop to javafx.fxml;
    exports com.example.hopnstop;
}