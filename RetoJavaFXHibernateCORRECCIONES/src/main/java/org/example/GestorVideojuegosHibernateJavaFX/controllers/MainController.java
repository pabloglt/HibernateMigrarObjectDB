package org.example.GestorVideojuegosHibernateJavaFX.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.GestorVideojuegosHibernateJavaFX.copy.Copia;
import org.example.GestorVideojuegosHibernateJavaFX.services.SimpleSessionService;
import org.example.GestorVideojuegosHibernateJavaFX.user.Usuario;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import org.example.GestorVideojuegosHibernateJavaFX.utils.JavaFXUtil;

import jakarta.persistence.EntityManager;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controlador principal de la aplicación.
 * Gestiona la visualización de la colección de copias del usuario, la administración
 * de películas para usuarios con privilegios y el acceso a las funciones de edición y borrado.
 * * @author Pablo González de Lema de Torres
 */
public class MainController implements Initializable {

    @FXML private Label welcomeText;
    @FXML private Label lblUsuario;
    @FXML private TableView<Copia> tabla;
    @FXML private TableColumn<Copia, String> cId;
    @FXML private TableColumn<Copia, String> cTitulo;
    @FXML private TableColumn<Copia, String> cEstado;
    @FXML private TableColumn<Copia, String> cSoporte;
    @FXML private Button btnAñadir;
    @FXML private Button btnBorrar;
    @FXML private Button btnEditar;
    @FXML private Button btnNuevaPelicula;

    private SimpleSessionService sessionService = new SimpleSessionService();

    /**
     * Inicializa la vista principal configurando la tabla, los permisos de administrador
     * y cargando los datos del usuario activo.
     * * @param url La ubicación para resolver rutas relativas.
     * @param resourceBundle Los recursos para localización.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Usuario actual = sessionService.getActive();

        if (actual != null) {
            lblUsuario.setText("Copias de: " + actual.getNombreUsuario());
            btnNuevaPelicula.setVisible(actual.getIsAdmin() != null && actual.getIsAdmin());
        }

        configurarTabla();
        refresh();
    }

    /**
     * Establece las factorías de celdas para las columnas de la tabla de copias.
     */
    private void configurarTabla() {
        cId.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId().toString()));
        cTitulo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPelicula().getTitulo()));
        cEstado.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEstado()));
        cSoporte.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getSoporte()));
    }

    /**
     * Sincroniza los datos de la sesión con la base de datos y actualiza la tabla de la interfaz.
     */
    private void refresh() {
        if (sessionService.getActive() == null) return;

        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            Usuario u = em.find(Usuario.class, sessionService.getActive().getId());
            if (u != null) {
                sessionService.update(u);
                tabla.setItems(FXCollections.observableArrayList(u.getCopias()));
            }
        } finally {
            em.close();
        }
    }

    /**
     * Abre la ventana modal para añadir una nueva copia a la colección.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void añadir(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/GestorVideojuegosHibernateJavaFX/añadir-copia-view.fxml"));
            Parent root = loader.load();
            AñadirCopiaController controller = loader.getController();

            Stage modalStage = new Stage();
            modalStage.setTitle("Añadir Nueva Copia");
            modalStage.setScene(new Scene(root));
            modalStage.initOwner(JavaFXUtil.getStage());
            modalStage.initModality(Modality.WINDOW_MODAL);
            controller.setStage(modalStage);

            modalStage.showAndWait();
            refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Elimina la copia seleccionada de la tabla tras sincronizar los cambios con la base de datos.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void borrar(ActionEvent actionEvent) {
        Copia seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            JavaFXUtil.showModal(Alert.AlertType.WARNING, "Atención", "Selección necesaria", "Seleccione una copia para borrar.");
            return;
        }

        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Copia aBorrar = em.find(Copia.class, seleccionada.getId());
            if (aBorrar != null) {
                Usuario u = aBorrar.getUsuario();
                if (u != null) u.getCopias().remove(aBorrar);

                em.remove(aBorrar);
            }
            em.getTransaction().commit();
            refresh();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    /**
     * Abre la ventana modal para editar los detalles de la copia seleccionada.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void editar(ActionEvent actionEvent) {
        Copia seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/GestorVideojuegosHibernateJavaFX/editar-copia-view.fxml"));
            Parent root = loader.load();
            EditarCopiaController controller = loader.getController();

            Stage modalStage = new Stage();
            modalStage.setScene(new Scene(root));
            modalStage.initOwner(JavaFXUtil.getStage());
            modalStage.initModality(Modality.WINDOW_MODAL);

            controller.setStage(modalStage);
            controller.setCopia(seleccionada);

            modalStage.showAndWait();
            refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Abre la ventana de creación de nuevas películas, disponible solo para administradores.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void añadirPeliculaAdmin(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/GestorVideojuegosHibernateJavaFX/nueva-pelicula-view.fxml"));
            Parent root = loader.load();
            NuevaPeliculaController controller = loader.getController();

            Stage modalStage = new Stage();
            modalStage.setScene(new Scene(root));
            modalStage.initModality(Modality.WINDOW_MODAL);
            controller.setStage(modalStage);

            modalStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Invoca el proceso de cierre de sesión desde el menú de la aplicación.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void salirAplicacion(ActionEvent actionEvent) {
        cerrarSesion(actionEvent);
    }

    /**
     * Finaliza la sesión actual y redirige al usuario a la pantalla de login.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void cerrarSesion(ActionEvent actionEvent) {
        sessionService.logout();
        JavaFXUtil.setScene("/org/example/GestorVideojuegosHibernateJavaFX/login-view.fxml");
    }

    /**
     * Muestra una ventana de información con instrucciones básicas de uso.
     * * @param actionEvent Evento que dispara la acción.
     */
    @FXML
    public void mostrarAyuda(ActionEvent actionEvent) {
        JavaFXUtil.showModal(Alert.AlertType.INFORMATION, "Ayuda", "Gestor CinemaAddict", "Usa los botones inferiores para gestionar tus copias.");
    }
}