package org.example.GestorVideojuegosHibernateJavaFX;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import java.io.IOException;

/**
 * Clase principal de la aplicación que extiende de {@link Application}.
 * Se encarga de la configuración del escenario principal, la inicialización de la
 * base de datos con datos de prueba y la liberación de recursos al cerrar.
 * * @author Pablo González de Lema de Torres
 */
public class App extends Application {

    private static Scene scene;

    /**
     * Inicia la interfaz gráfica de usuario.
     * Configura el escenario inicial cargando la vista de inicio de sesión.
     * * @param stage El escenario principal de la aplicación.
     * @throws IOException Si ocurre un error al cargar el archivo FXML.
     */
    @Override
    public void start(Stage stage) throws IOException {
        org.example.GestorVideojuegosHibernateJavaFX.utils.JavaFXUtil.initStage(stage);
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("login-view.fxml"));
        scene = new Scene(fxmlLoader.load(), 400, 300);
        stage.setTitle("Gestor de Películas - Login");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Realiza las tareas de inicialización antes de mostrar la interfaz.
     * Verifica la existencia de datos en la base de datos y crea registros de prueba
     * para usuarios y películas si el sistema se encuentra vacío.
     * * @throws Exception Si ocurre un error durante la conexión o persistencia inicial.
     */
    @Override
    public void init() throws Exception {
        DataProvider.getEntityManagerFactory();

        var usuarioRepo = new org.example.GestorVideojuegosHibernateJavaFX.user.UsuarioRepository();
        if (usuarioRepo.findAll().isEmpty()) {
            var admin = new org.example.GestorVideojuegosHibernateJavaFX.user.Usuario();
            admin.setNombreUsuario("juanperez");
            admin.setContraseña("password123");
            usuarioRepo.save(admin);
        }

        var peliculaRepo = new org.example.GestorVideojuegosHibernateJavaFX.movie.PeliculaRepository();

        if (peliculaRepo.findAll().isEmpty()) {
            var p1 = new org.example.GestorVideojuegosHibernateJavaFX.movie.Pelicula();
            p1.setTitulo("El Señor de los Anillos");
            p1.setDirector("Peter Jackson");
            p1.setGenero("Fantasía");
            p1.setAño(2001);

            var p2 = new org.example.GestorVideojuegosHibernateJavaFX.movie.Pelicula();
            p2.setTitulo("Matrix");
            p2.setDirector("Hermanas Wachowski");
            p2.setGenero("Ciencia Ficción");
            p2.setAño(1999);

            peliculaRepo.save(p1);
            peliculaRepo.save(p2);
        }
    }

    /**
     * Método que se ejecuta al cerrar la aplicación.
     * Asegura el cierre de la conexión con la base de datos de objetos y libera los recursos del sistema.
     * * @throws Exception Si ocurre un error al detener los servicios.
     */
    @Override
    public void stop() throws Exception {
        DataProvider.shutdown();
        super.stop();
    }

    /**
     * Punto de entrada estándar para el lanzamiento de la aplicación JavaFX.
     * * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        launch();
    }
}