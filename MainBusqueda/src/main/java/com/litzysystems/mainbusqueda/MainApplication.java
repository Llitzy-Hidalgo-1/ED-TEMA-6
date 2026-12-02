
package com.litzysystems.mainbusqueda;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        URL recurso = MainApplication.class.getResource(
                "/com/litzysystems/mainbusqueda/search-view.fxml"
        );

        if (recurso == null) {
            throw new RuntimeException(
                    "No se encontró search-view.fxml. Verifica su ubicación en resources."
            );
        }

        FXMLLoader loader = new FXMLLoader(recurso);
        Scene scene = new Scene(loader.load(), 1250, 790);

        stage.setTitle("MÉTODOS DE BÚSQUEDA - UNIDAD 6");
        stage.setMinWidth(1050);
        stage.setMinHeight(700);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
