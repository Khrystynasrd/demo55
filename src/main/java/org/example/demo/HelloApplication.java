package org.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Головне вікно
        FXMLLoader mainLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene mainScene = new Scene(mainLoader.load(), 600, 550);
        stage.setTitle("Hello!");
        stage.setScene(mainScene);
        stage.show();

        // Друге вікно (редагування контакту)
        FXMLLoader editLoader = new FXMLLoader(HelloApplication.class.getResource("edit.fxml"));
        Scene editScene = new Scene(editLoader.load(), 400, 300);
        Stage editStage = new Stage();
        editStage.setTitle("edit");
        editStage.setScene(editScene);
        editStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
