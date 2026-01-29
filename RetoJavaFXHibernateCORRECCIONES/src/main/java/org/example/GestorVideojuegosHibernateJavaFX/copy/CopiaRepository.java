package org.example.GestorVideojuegosHibernateJavaFX.copy;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import org.example.GestorVideojuegosHibernateJavaFX.utils.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio encargado de la gestión de persistencia para la entidad Copia.
 * Implementa la interfaz genérica Repository utilizando Jakarta Persistence (JPA).
 * * @author Pablo González de Lema de Torres
 */
public class CopiaRepository implements Repository<Copia> {

    /**
     * Guarda o actualiza una entidad Copia en la base de datos.
     * * @param entity La entidad copia a persistir.
     * @return La instancia de la copia gestionada por el EntityManager.
     */
    @Override
    public Copia save(Copia entity) {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Copia saved = em.merge(entity);
            em.getTransaction().commit();
            return saved;
        } finally {
            em.close();
        }
    }

    /**
     * Elimina una entidad Copia de la base de datos.
     * * @param entity La entidad que se desea eliminar.
     * @return Un Optional que contiene la entidad eliminada, o vacío si no existía.
     */
    @Override
    public Optional<Copia> delete(Copia entity) {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Copia managedEntity = em.find(Copia.class, entity.getId());
            if (managedEntity != null) {
                em.remove(managedEntity);
            }
            em.getTransaction().commit();
            return Optional.ofNullable(managedEntity);
        } finally {
            em.close();
        }
    }

    /**
     * Busca una copia por su identificador único.
     * * @param id El identificador de la copia.
     * @return Un Optional con la copia encontrada o vacío si no hay coincidencias.
     */
    @Override
    public Optional<Copia> findById(Long id) {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            return Optional.ofNullable(em.find(Copia.class, id.intValue()));
        } finally {
            em.close();
        }
    }

    /**
     * Recupera todas las copias almacenadas en la base de datos.
     * * @return Una lista con todas las entidades Copia.
     */
    @Override
    public List<Copia> findAll() {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Copia> query = em.createQuery("SELECT c FROM Copia c", Copia.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Cuenta el número total de copias registradas.
     * * @return El número total de registros.
     */
    @Override
    public Long count() {
        EntityManager em =  DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT COUNT(c) FROM Copia c", Long.class).getSingleResult();
        } finally {
            em.close();
        }
    }

    /**
     * Elimina una copia buscando previamente por su identificador.
     * * @param id El identificador de la copia a borrar.
     * @return Un Optional con la entidad eliminada.
     */
    @Override
    public Optional<Copia> deleteById(Long id) {
        return findById(id).flatMap(this::delete);
    }
}