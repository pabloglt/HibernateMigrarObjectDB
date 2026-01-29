package org.example.GestorVideojuegosHibernateJavaFX.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import lombok.Getter;

import java.io.IOException;
/**
 * Clase de utilidades para facilitar el manejo de la interfaz JavaFX.
 * <p>
 * Agrupa métodos estáticos (comunes) para tareas repetitivas como cambiar de pantalla
 * (cargar FXML) o mostrar ventanas emergentes de alerta. Así no tenemos que copiar
 * y pegar el mismo código en todos los controladores.
 * * @author Pablo González de Lema
 * @version 1.0
 */

public class JavaFXUtil {

    @Getter
    private static Stage stage;

    private JavaFXUtil() {}

    public static void initStage(Stage stage) {
        JavaFXUtil.stage = stage;
    }

    public static <T> T setScene(String fxml){
        try{
            FXMLLoader loader = new FXMLLoader(JavaFXUtil.class.getResource(fxml));
            Parent root = loader.load();
            T controller = loader.getController();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
            return controller;
        }
        catch(IOException ex){
            ex.printStackTrace();
        }
        return null;
    }

    public static void showModal(Alert.AlertType type, String title, String header, String content){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.initOwner(stage);
        alert.showAndWait();
    }

}
