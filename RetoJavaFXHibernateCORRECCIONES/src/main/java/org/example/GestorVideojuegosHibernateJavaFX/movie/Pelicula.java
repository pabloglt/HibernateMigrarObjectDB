package org.example.GestorVideojuegosHibernateJavaFX.movie;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

/**
 * Clase Entidad que representa una película en el sistema.
 * <p>
 * Esta clase mapea la tabla "pelicula" de la base de datos.
 * Contiene la información general e "inmutable" de la obra (título, año, director...),
 * que es compartida por todas las copias físicas que puedan existir.
 * * @author Pablo González de Lema
 * @version 1.0
 */

@Entity
@Table(name="pelicula")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pelicula implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titulo;
    private String genero;
    private Integer año;
    private String descripcion;
    private String director;

    @Override
    public String toString() {
        return "Película: " + titulo + " (" + año + ")\n" +
                "Género: " + genero + "\n" +
                "Director: " + director;
    }
}