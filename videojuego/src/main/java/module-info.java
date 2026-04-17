module com.videojuego {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    opens com.videojuego to javafx.fxml;
    exports com.videojuego;
}
