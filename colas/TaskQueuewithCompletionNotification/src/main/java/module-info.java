module com.crissystems.taskqueuewithcompletionnotification {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.crissystems.taskqueuewithcompletionnotification to javafx.fxml;
    exports com.crissystems.taskqueuewithcompletionnotification;
    exports com.crissystems.taskqueuewithcompletionnotification.controller;
    opens com.crissystems.taskqueuewithcompletionnotification.controller to javafx.fxml;
}