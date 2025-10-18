module com.crissystems.listofstrings {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.listofstrings to javafx.fxml;
    exports com.crissystems.listofstrings;
    exports com.crissystems.listofstrings.controller;
    opens com.crissystems.listofstrings.controller to javafx.fxml;
}