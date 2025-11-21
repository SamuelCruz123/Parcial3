package org.uniquindio.edu.co.poo.parcial3.App;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/uniquindio/edu/co/poo/parcial3/View/DashBoard.fxml")
        );

        Scene scene = new Scene(loader.load());
        stage.setTitle("Sistema de Gestión de Citas - Clínica");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
