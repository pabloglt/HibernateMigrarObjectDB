package org.example.GestorVideojuegosHibernateJavaFX.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import org.example.GestorVideojuegosHibernateJavaFX.services.AuthService;
import org.example.GestorVideojuegosHibernateJavaFX.services.SimpleSessionService;
import org.example.GestorVideojuegosHibernateJavaFX.user.Usuario;
import org.example.GestorVideojuegosHibernateJavaFX.user.UsuarioRepository;
import org.example.GestorVideojuegosHibernateJavaFX.utils.JavaFXUtil;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

/**
 * Controlador para la vista de inicio de sesión (Login).
 * Se encarga de validar las credenciales del usuario y gestionar el acceso a la aplicación principal.
 * * @author Pablo González de Lema de Torres
 */
public class LoginController implements Initializable {
    @FXML private TextField txtContraseña;
    @FXML private TextField txtCorreo;
    @FXML private Label info;

    private UsuarioRepository usuarioRepository;
    private AuthService authService;

    /**
     * Inicializa los servicios y repositorios necesarios para la autenticación al cargar la vista.
     * * @param url La ubicación utilizada para resolver rutas relativas del objeto raíz.
     * @param resourceBundle Los recursos utilizados para localizar el objeto raíz.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        usuarioRepository = new UsuarioRepository();
        authService = new AuthService(usuarioRepository);
    }

    /**
     * Gestiona el proceso de autenticación del usuario.
     * Si las credenciales son válidas, inicia la sesión y cambia a la vista principal.
     * En caso contrario, muestra un mensaje de error en la interfaz.
     * * @param actionEvent El evento de acción que dispara el intento de acceso.
     */
    @FXML
    public void entrar(ActionEvent actionEvent) {
        String userText = txtCorreo.getText();
        String passText = txtContraseña.getText();

        Optional<Usuario> user = authService.validateUser(userText, passText);

        if (user.isPresent()){
            SimpleSessionService sessionService = new SimpleSessionService();
            sessionService.login(user.get());
            JavaFXUtil.setScene("/org/example/GestorVideojuegosHibernateJavaFX/main-view.fxml");
        } else {
            info.setText("Usuario o contraseña incorrectos.");
            info.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     * Finaliza la ejecución de la aplicación.
     * * @param actionEvent El evento de acción que dispara la salida.
     */
    @FXML
    public void Salir(ActionEvent actionEvent) {
        System.exit(0);
    }
}