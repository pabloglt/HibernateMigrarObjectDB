package org.example.GestorVideojuegosHibernateJavaFX.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lombok.Setter;
import org.example.GestorVideojuegosHibernateJavaFX.movie.Pelicula;
import org.example.GestorVideojuegosHibernateJavaFX.movie.PeliculaRepository;
import org.example.GestorVideojuegosHibernateJavaFX.utils.JavaFXUtil;

import jakarta.persistence.EntityManager;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;

/**
 * Controlador para la interfaz de creación de nuevas películas en el sistema.
 * Permite a los usuarios con permisos administrativos registrar títulos en el catálogo general.
 * * @author Pablo González de Lema de Torres
 */
public class NuevaPeliculaController {

    @FXML private TextField txtTitulo;
    @FXML private TextField txtGenero;
    @FXML private TextField txtAño;
    @FXML private TextField txtDirector;
    @FXML private TextArea txtDescripcion;
    @FXML private Button btnGuardar;

    /**
     * Stage de la ventana actual para permitir su cierre tras la operación de guardado o cancelación.
     */
    @Setter private Stage stage;

    private PeliculaRepository peliculaRepository = new PeliculaRepository();

    /**
     * Recopila los datos de la interfaz, valida que los campos obligatorios estén presentes
     * y persiste la nueva película en la base de datos a través del repositorio.
     * * @param actionEvent El evento de acción que dispara el proceso de guardado.
     */
    @FXML
    public void guardar(ActionEvent actionEvent) {
        try {
            if (txtTitulo.getText().isEmpty() || txtAño.getText().isEmpty()) {
                JavaFXUtil.showModal(Alert.AlertType.WARNING, "Validación", "Campos requeridos", "El título y el año son obligatorios.");
                return;
            }

            Pelicula nuevaPelicula = new Pelicula();
            nuevaPelicula.setTitulo(txtTitulo.getText());
            nuevaPelicula.setGenero(txtGenero.getText());
            nuevaPelicula.setDirector(txtDirector.getText());
            nuevaPelicula.setDescripcion(txtDescripcion.getText());

            try {
                nuevaPelicula.setAño(Integer.parseInt(txtAño.getText()));
            } catch (NumberFormatException e) {
                JavaFXUtil.showModal(Alert.AlertType.ERROR, "Error", "Año inválido", "El año debe ser un número entero.");
                return;
            }

            peliculaRepository.save(nuevaPelicula);

            JavaFXUtil.showModal(Alert.AlertType.INFORMATION, "Éxito", "Película Guardada", "La película se ha añadido al catálogo correctamente.");

            if (stage != null) stage.close();

        } catch (Exception e) {
            e.printStackTrace();
            JavaFXUtil.showModal(Alert.AlertType.ERROR, "Error de Persistencia", "No se pudo guardar", "Error al conectar con la base de datos de objetos.");
        }
    }

    /**
     * Descarta los cambios realizados y cierra la ventana de creación.
     * * @param actionEvent El evento de acción que dispara la cancelación.
     */
    @FXML
    public void cancelar(ActionEvent actionEvent) {
        if (stage != null) stage.close();
    }
}