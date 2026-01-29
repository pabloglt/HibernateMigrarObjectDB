package org.example.GestorVideojuegosHibernateJavaFX.services;

import org.example.GestorVideojuegosHibernateJavaFX.user.Usuario; // CAMBIO: Importamos Usuario

import java.util.HashMap;

/**
 * Implementación simple del servicio de sesión.
 * <p>
 * Esta clase utiliza variables estáticas (static) para guardar al usuario activo.
 * Al ser estáticas, estas variables son compartidas por toda la aplicación, lo que
 * nos permite acceder a los datos del usuario logueado desde cualquier controlador
 * sin tener que pasarlo manualmente de una ventana a otra.
 * * @author Pablo González de Lema
 * @version 1.0
 */
public class SimpleSessionService implements SessionService<Usuario> {

    private static Usuario activeUser = null;
    private static HashMap<String,Object> data = new HashMap<String,Object>();

    public void login(Usuario user) {
        activeUser = user;
    }

    public void update(Usuario user) {
        activeUser = user;
    }

    public boolean isLoggedIn(){
        return activeUser != null;
    }

    public void logout() {
        activeUser = null;
        data.clear();
    }

    @Override
    public Usuario getActive() { return activeUser; }

    @Override
    public void setObject(String key, Object o) { data.put(key,o); }

    @Override
    public Object getObject(String key) { return data.get(key); }
}