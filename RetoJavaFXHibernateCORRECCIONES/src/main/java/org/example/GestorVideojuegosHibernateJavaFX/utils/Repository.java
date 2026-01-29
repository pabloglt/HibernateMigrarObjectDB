package org.example.GestorVideojuegosHibernateJavaFX.utils;

import java.util.List;
import java.util.Optional;
/**
 * Interfaz genérica que define las operaciones básicas de base de datos.
 * <p>
 * Funciona como una plantilla para todos los Repositorios de la aplicación.
 * Define los métodos CRUD (Crear, Leer, Actualizar, Borrar) estándar.
 * Al usar el genérico {@code <T>}, nos sirve igual para gestionar Películas,
 * Usuarios o Copias sin tener que reescribir los nombres de los métodos.
 * * @author Pablo González de Lema
 * @version 1.0
 * @param <T> El tipo de objeto (Entidad) que vamos a manejar (ej: Pelicula, Usuario).
 */

public interface Repository<T> {

    T save(T entity);
    Optional<T> delete(T entity);
    Optional<T> deleteById(Long id);

    Optional<T> findById(Long id);
    List<T> findAll();
    Long count();
}
