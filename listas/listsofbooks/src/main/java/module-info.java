module com.crissystems.listsofbooks {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.listsofbooks to javafx.fxml;
    exports com.crissystems.listsofbooks;
    exports com.crissystems.listsofbooks.controller;
    opens com.crissystems.listsofbooks.controller to javafx.fxml;
}