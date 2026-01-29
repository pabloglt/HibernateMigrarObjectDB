package org.example.GestorVideojuegosHibernateJavaFX.movie;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import org.example.GestorVideojuegosHibernateJavaFX.utils.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio encargado de la gestión de persistencia para la entidad Pelicula.
 * Implementa la interfaz genérica Repository utilizando JPA para interactuar con la base de datos de objetos.
 * * @author Pablo González de Lema de Torres
 */
public class PeliculaRepository implements Repository<Pelicula> {

    /**
     * Guarda o actualiza una película en la base de datos.
     * * @param entity La entidad Pelicula que se desea persistir.
     * @return La instancia de la película gestionada por el contexto de persistencia.
     */
    @Override
    public Pelicula save(Pelicula entity) {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Pelicula saved = em.merge(entity);
            em.getTransaction().commit();
            return saved;
        } finally {
            em.close();
        }
    }

    /**
     * Recupera el catálogo completo de películas registradas.
     * * @return Una lista que contiene todas las entidades Pelicula.
     */
    @Override
    public List<Pelicula> findAll() {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Pelicula> query = em.createQuery("SELECT p FROM Pelicula p", Pelicula.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Busca una película específica mediante su identificador único.
     * * @param id El identificador de la película.
     * @return Un Optional que contiene la película si se encuentra, o vacío en caso contrario.
     */
    @Override
    public Optional<Pelicula> findById(Long id) {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            return Optional.ofNullable(em.find(Pelicula.class, id.intValue()));
        } finally {
            em.close();
        }
    }

    /**
     * Elimina una película de la base de datos.
     * Actualmente devuelve un Optional vacío para mantener compatibilidad.
     * * @param entity La película a eliminar.
     * @return Un Optional vacío.
     */
    @Override
    public Optional<Pelicula> delete(Pelicula entity) {
        return Optional.empty();
    }

    /**
     * Elimina una película basándose en su identificador.
     * Actualmente devuelve un Optional vacío para mantener compatibilidad.
     * * @param id El identificador de la película a eliminar.
     * @return Un Optional vacío.
     */
    @Override
    public Optional<Pelicula> deleteById(Long id) {
        return Optional.empty();
    }

    /**
     * Devuelve el conteo total de películas.
     * Actualmente devuelve 0L para mantener compatibilidad.
     * * @return El número total de registros (por defecto 0).
     */
    @Override
    public Long count() {
        return 0L;
    }
}