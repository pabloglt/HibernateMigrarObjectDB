package org.example.GestorVideojuegosHibernateJavaFX.copy;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.GestorVideojuegosHibernateJavaFX.movie.Pelicula;
import org.example.GestorVideojuegosHibernateJavaFX.user.Usuario;

import java.io.Serializable;

/**
 * Clase que representa una copia física de una película.
 * <p>
 * En la base de datos, esta clase es la tabla "copia".
 * Sirve para relacionar una Película (el título, director, etc.) con un Usuario específico.
 * Además, guarda datos propios de la copia física como su estado o el formato (DVD, Blu-ray).
 * * @author Pablo González de Lema
 * @version 1.0
 */
@Entity
@Table(name="copia")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Copia implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String estado;
    private String soporte;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_pelicula")
    private Pelicula pelicula;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Override
    public String toString() {
        return pelicula.toString() + "\n" +
                "--- Detalle de Copia ---\n" +
                "ID Copia: " + id + "\n" +
                "Estado: " + estado + "\n" +
                "Soporte: " + soporte;
    }
}
