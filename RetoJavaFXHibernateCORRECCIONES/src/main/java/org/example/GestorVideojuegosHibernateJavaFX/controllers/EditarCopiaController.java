package org.example.GestorVideojuegosHibernateJavaFX.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lombok.Setter;
import org.example.GestorVideojuegosHibernateJavaFX.copy.Copia;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import org.example.GestorVideojuegosHibernateJavaFX.utils.JavaFXUtil;
import jakarta.persistence.EntityManager;

/**
 * Controlador para la interfaz de edición de copias existentes.
 * Permite modificar los atributos de una copia y sincronizar los cambios en la base de datos.
 * * @author Pablo González de Lema de Torres
 */
public class EditarCopiaController {

    @FXML private Label lblTituloPelicula;
    @FXML private Label lblIdCopia;
    @FXML private TextField txtEstado;
    @FXML private TextField txtSoporte;

    private Copia copiaActual;

    /**
     * Stage de la ventana actual para permitir su cierre tras las operaciones.
     */
    @Setter private Stage stage;

    /**
     * Carga los datos de la copia seleccionada en los campos de la interfaz.
     * * @param copia Objeto de tipo Copia que se desea editar.
     */
    public void setCopia(Copia copia) {
        this.copiaActual = copia;
        lblIdCopia.setText(String.valueOf(copia.getId()));
        lblTituloPelicula.setText("Película: " + copia.getPelicula().getTitulo());
        txtEstado.setText(copia.getEstado());
        txtSoporte.setText(copia.getSoporte());
    }

    /**
     * Actualiza la información de la copia en la base de datos con los valores introducidos.
     * Gestiona la transacción JPA y muestra una confirmación al finalizar.
     * * @param actionEvent El evento de acción que dispara el guardado.
     */
    @FXML
    public void guardar(ActionEvent actionEvent) {
        if (copiaActual == null) return;

        copiaActual.setEstado(txtEstado.getText());
        copiaActual.setSoporte(txtSoporte.getText());

        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(copiaActual);
            em.getTransaction().commit();

            JavaFXUtil.showModal(Alert.AlertType.INFORMATION, "Éxito", "Copia modificada", "Los datos se han guardado correctamente.");
            if (stage != null) stage.close();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}