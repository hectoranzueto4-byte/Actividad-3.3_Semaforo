module com.yazidsistems.app.semaforo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.yazidsistems.app.semaforo to javafx.fxml;
    exports com.yazidsistems.app.semaforo;
}