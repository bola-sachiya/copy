module lk.ijse.memoclips {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    requires java.desktop;
    requires jakarta.mail;


    opens lk.ijse.memoclips.controller to javafx.fxml;
    opens lk.ijse.memoclips to javafx.graphics;
    opens lk.ijse.memoclips.dto.Tm to javafx.base;

    exports lk.ijse.memoclips;
    exports lk.ijse.memoclips.controller;
}