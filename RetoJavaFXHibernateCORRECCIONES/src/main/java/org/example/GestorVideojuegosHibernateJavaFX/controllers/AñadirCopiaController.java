package org.example.GestorVideojuegosHibernateJavaFX.controllers;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lombok.Setter;
import org.example.GestorVideojuegosHibernateJavaFX.copy.Copia;
import org.example.GestorVideojuegosHibernateJavaFX.movie.Pelicula;
import org.example.GestorVideojuegosHibernateJavaFX.movie.PeliculaRepository;
import org.example.GestorVideojuegosHibernateJavaFX.services.SimpleSessionService;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import org.example.GestorVideojuegosHibernateJavaFX.utils.JavaFXUtil;

import jakarta.persistence.EntityManager;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controlador para la interfaz de añadir una nueva copia de una película.
 * Gestiona la interacción entre la vista FXML y la persistencia de datos mediante JPA.
 * * @author Pablo González de Lema de Torres
 */
public class AñadirCopiaController implements Initializable {

    @FXML private ComboBox<Pelicula> cmbPelicula;
    @FXML private TextField txtEstado;
    @FXML private TextField txtSoporte;

    /**
     * Stage de la ventana actual para permitir su cierre programático.
     */
    @Setter private Stage stage;

    private PeliculaRepository peliculaRepository = new PeliculaRepository();
    private SimpleSessionService sessionService = new SimpleSessionService();

    /**
     * Inicializa el controlador, cargando la lista de películas disponibles en el ComboBox.
     * * @param url La ubicación relativa del objeto raíz.
     * @param resourceBundle Los recursos utilizados para localizar el objeto raíz.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        List<Pelicula> peliculas = peliculaRepository.findAll();
        cmbPelicula.setItems(FXCollections.observableArrayList(peliculas));
    }

    /**
     * Procesa el guardado de una nueva copia vinculada a una película y al usuario activo.
     * Realiza la persistencia a través de un EntityManager gestionando la transacción.
     * * @param actionEvent El evento de acción que dispara el método.
     */
    @FXML
    public void guardar(ActionEvent actionEvent) {
        Pelicula peliculaSeleccionada = cmbPelicula.getSelectionModel().getSelectedItem();
        if (peliculaSeleccionada == null) {
            JavaFXUtil.showModal(Alert.AlertType.WARNING, "Error", "Selección Requerida", "Debe seleccionar una película.");
            return;
        }

        Copia newCopia = new Copia();
        newCopia.setEstado(txtEstado.getText());
        newCopia.setSoporte(txtSoporte.getText());
        newCopia.setPelicula(peliculaSeleccionada);

        sessionService.getActive().addCopia(newCopia);

        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(sessionService.getActive());
            em.getTransaction().commit();

            JavaFXUtil.showModal(Alert.AlertType.INFORMATION, "Éxito", "Copia Creada", "Agregada correctamente.");
            if (stage != null) stage.close();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    /**
     * Cierra la ventana actual sin realizar ninguna acción de guardado.
     * * @param actionEvent El evento de acción que dispara el método.
     */
    @FXML
    public void cancelar(ActionEvent actionEvent) {
        if (stage != null) stage.close();
    }
}