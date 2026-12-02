
module com.litzysystems.metodosbusqueda {

    requires javafx.controls;
    requires javafx.fxml;

    exports com.litzysystems.mainbusqueda to javafx.graphics;
    exports com.litzysystems.mainbusqueda.clase;
    exports com.litzysystems.mainbusqueda.controller;

    opens com.litzysystems.mainbusqueda to javafx.fxml;
    opens com.litzysystems.mainbusqueda.controller to javafx.fxml;
}
