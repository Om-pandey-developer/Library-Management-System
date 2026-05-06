package com.university.lms.util;

import com.university.lms.MainApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class UIHelpers {

    public static void navigate(Stage stage, String fxmlPath, String title) {
        try {
            URL url = MainApplication.class.getResource(fxmlPath);
            if (url == null) {
                System.err.println("Could not find FXML: " + fxmlPath);
                return;
            }
            Parent root = FXMLLoader.load(url);
            stage.setTitle(title);
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
