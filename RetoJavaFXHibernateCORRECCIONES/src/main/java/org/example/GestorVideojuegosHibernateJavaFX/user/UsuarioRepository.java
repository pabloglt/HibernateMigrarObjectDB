package org.example.GestorVideojuegosHibernateJavaFX.user;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.GestorVideojuegosHibernateJavaFX.utils.DataProvider;
import org.example.GestorVideojuegosHibernateJavaFX.utils.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio encargado de la gestión de persistencia para la entidad Usuario.
 * Proporciona métodos específicos para la búsqueda por credenciales y la gestión general de usuarios.
 * * @author Pablo González de Lema de Torres
 */
public class UsuarioRepository implements Repository<Usuario> {

    /**
     * Busca un usuario en la base de datos basándose en su nombre de usuario único.
     * * @param nombreUsuario El nombre de usuario a buscar.
     * @return Un Optional que contiene el Usuario si existe, o vacío en caso de error o no encontrar coincidencias.
     */
    public Optional<Usuario> findByNombreUsuario(String nombreUsuario) {
        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Usuario> query = em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.nombreUsuario = :nombre", Usuario.class);
            query.setParameter("nombre", nombreUsuario);
            return Optional.ofNullable(query.getSingleResult());
        } catch (Exception e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }

    /**
     * Guarda o actualiza un usuario en el sistema.
     * * @param entity La entidad Usuario que se desea persistir.
     * @return La instancia del usuario gestionada por el contexto de persistencia.
     */
    @Override
    public Usuario save(Usuario entity) {
        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Usuario saved = em.merge(entity);
            em.getTransaction().commit();
            return saved;
        } finally {
            em.close();
        }
    }

    /**
     * Obtiene la lista completa de usuarios registrados.
     * * @return Una lista con todas las entidades Usuario.
     */
    @Override
    public List<Usuario> findAll() {
        EntityManager em = DataProvider.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT u FROM Usuario u", Usuario.class).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Método no implementado para la eliminación de usuarios.
     * * @param entity El usuario a eliminar.
     * @return Un Optional vacío.
     */
    @Override public Optional<Usuario> delete(Usuario entity) { return Optional.empty(); }

    /**
     * Método no implementado para la eliminación por ID.
     * * @param id El identificador del usuario.
     * @return Un Optional vacío.
     */
    @Override public Optional<Usuario> deleteById(Long id) { return Optional.empty(); }

    /**
     * Método no implementado para la búsqueda por ID numérico.
     * * @param id El identificador del usuario.
     * @return Un Optional vacío.
     */
    @Override public Optional<Usuario> findById(Long id) { return Optional.empty(); }

    /**
     * Devuelve el conteo total de usuarios.
     * * @return Valor por defecto 0L.
     */
    @Override public Long count() { return 0L; }
}