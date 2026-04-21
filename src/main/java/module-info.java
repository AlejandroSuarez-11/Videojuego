module com.example.videojuego {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.videojuego to javafx.fxml;
    exports com.example.videojuego;
}