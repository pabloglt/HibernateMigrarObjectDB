package org.example.GestorVideojuegosHibernateJavaFX.services;

import org.example.GestorVideojuegosHibernateJavaFX.user.Usuario;
import org.example.GestorVideojuegosHibernateJavaFX.user.UsuarioRepository;
import java.util.Optional;

/**
 * Servicio encargado de la lógica de autenticación de usuarios.
 * Proporciona métodos para validar las credenciales de acceso contra el repositorio de usuarios.
 * * @author Pablo González de Lema de Torres
 */
public class AuthService {

    private UsuarioRepository usuarioRepository;

    /**
     * Construye un nuevo servicio de autenticación.
     * * @param usuarioRepository El repositorio de usuarios que se utilizará para las consultas.
     */
    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Valida si las credenciales proporcionadas corresponden a un usuario registrado.
     * Verifica la existencia del nombre de usuario y la coincidencia de la contraseña.
     * * @param nombreUsuario El nombre de usuario introducido.
     * @param contraseña La contraseña introducida.
     * @return Un Optional que contiene el objeto Usuario si la validación es exitosa, o vacío en caso contrario.
     */
    public Optional<Usuario> validateUser(String nombreUsuario, String contraseña) {
        Optional<Usuario> user = usuarioRepository.findByNombreUsuario(nombreUsuario);

        if (user.isPresent() && user.get().getContraseña().equals(contraseña)) {
            return user;
        }
        return Optional.empty();
    }
}