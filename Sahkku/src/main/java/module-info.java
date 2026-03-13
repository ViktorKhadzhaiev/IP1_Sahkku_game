module com.kdg.sahkku {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.graphics;
    requires javafx.base;

    opens com.kdg.sahkku to javafx.fxml;
    exports com.kdg.sahkku;
}