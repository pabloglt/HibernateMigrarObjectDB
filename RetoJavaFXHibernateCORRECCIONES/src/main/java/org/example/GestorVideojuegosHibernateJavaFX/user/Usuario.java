package org.example.GestorVideojuegosHibernateJavaFX.user;

import jakarta.persistence.*;
import lombok.Data;
import org.example.GestorVideojuegosHibernateJavaFX.copy.Copia;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Entidad que representa a un usuario de la aplicación.
 * <p>
 * Mapea la tabla "usuario" de la base de datos.
 * Esta clase guarda la información de inicio de sesión (nombre y contraseña),
 * si el usuario tiene permisos de administrador, y la lista de copias de películas
 * que le pertenecen.
 * * @author Pablo González de Lema
 * @version 1.0
 */

@Data
@Entity
@Table(name="usuario")
public class Usuario implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="nombre_usuario")
    private String nombreUsuario;

    private String contraseña;

    @Column(name="is_admin")
    private Boolean isAdmin;

    @OneToMany(cascade={CascadeType.ALL}, mappedBy = "usuario", fetch = FetchType.EAGER)
    private List<Copia> copias = new ArrayList<>();

    public void addCopia(Copia c){
        c.setUsuario(this);
        this.copias.add(c);
    }
}