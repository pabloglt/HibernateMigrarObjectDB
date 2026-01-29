package org.example.GestorVideojuegosHibernateJavaFX;

import javafx.application.Application;
/**
 * Clase lanzadora auxiliar.
 * <p>
 * Se utiliza para arrancar la aplicación de forma segura.
 * A veces, si intentamos ejecutar directamente la clase {@code App} (que hereda de Application)
 * desde un archivo JAR empaquetado, Java puede dar errores de configuración de módulos.
 * Esta clase sirve de "puente" para evitar esos problemas técnicos.
 * * @author Pablo González de Lema
 * @version 1.0
 */

public class Launcher {
    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
