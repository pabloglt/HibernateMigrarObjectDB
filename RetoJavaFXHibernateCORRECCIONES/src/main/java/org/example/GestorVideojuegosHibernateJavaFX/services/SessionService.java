package org.example.GestorVideojuegosHibernateJavaFX.services;

/**
 * Interfaz genérica para gestionar la sesión de usuario en la aplicación.
 * <p>
 * Define las reglas básicas que debe cumplir cualquier servicio de sesión:
 * poder hacer login, logout, verificar si hay alguien conectado y guardar
 * datos temporales mientras la app está abierta.
 * * @author Pablo González de Lema
 * @version 1.0
 * @param <T> El tipo de objeto Usuario que vamos a guardar en la sesión.
 */

public interface SessionService<T> {
    void login(T u);
    boolean isLoggedIn();
    void logout();
    T getActive();

    void setObject( String key, Object o );
    Object getObject(String key);
}
