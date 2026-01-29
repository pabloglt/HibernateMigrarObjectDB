package org.example.GestorVideojuegosHibernateJavaFX.utils;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase utilitaria para gestionar la fábrica de objetos EntityManager (EntityManagerFactory).
 * Se encarga de la conexión inicial con la base de datos de objetos y de su cierre controlado.
 * * @author Pablo González de Lema de Torres
 */
public class DataProvider {

    private static EntityManagerFactory emf;

    /**
     * Obtiene la instancia única de la fábrica de gestores de entidades.
     * Si no existe, intenta crear una nueva apuntando al archivo de base de datos "data.odb".
     * * @return La instancia de EntityManagerFactory.
     * @throws ExceptionInInitializerError Si ocurre un error crítico al inicializar la persistencia.
     */
    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            try {
                emf = Persistence.createEntityManagerFactory("data.odb");
            } catch (Throwable ex) {
                ex.printStackTrace();
                throw new ExceptionInInitializerError(ex);
            }
        }
        return emf;
    }

    /**
     * Cierra la fábrica de gestores de entidades si está abierta, liberando los recursos de la base de datos.
     */
    public static void shutdown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("Base de datos cerrada.");
        }
    }
}