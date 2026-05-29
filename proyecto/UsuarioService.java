package proyecto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuarioService {

    private static final String TIPO_ADMIN = "ADMIN";
    private static final String ESTADO_ACTIVO = "ACTIVO";
    private static final Logger LOGGER = Logger.getLogger(UsuarioService.class.getName());

    private final List<Usuario> usuarios = new ArrayList<>();

    public Usuario guardarUsuario(String nombre) {
        LOGGER.info("Guardando usuario...");
        Usuario usuario = new Usuario(nombre, TIPO_ADMIN, ESTADO_ACTIVO);
        usuarios.add(usuario);
        LOGGER.log(Level.INFO, "Nombre: {0}", nombre);
        LOGGER.log(Level.INFO, "Tipo: {0}", TIPO_ADMIN);
        LOGGER.log(Level.INFO, "Estado: {0}", ESTADO_ACTIVO);
        LOGGER.info("Usuario registrado correctamente.");
        return usuario;
    }

    public boolean eliminarUsuario(String nombre) {
        Iterator<Usuario> it = usuarios.iterator();
        while (it.hasNext()) {
            Usuario u = it.next();
            if (u.getNombre().equals(nombre)) {
                it.remove();
                LOGGER.log(Level.INFO, "Eliminando usuario: {0}", nombre);
                return true;
            }
        }
        LOGGER.log(Level.WARNING, "Usuario no encontrado: {0}", nombre);
        return false;
    }

    public boolean actualizarUsuario(String nombreActual, String nuevoNombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equals(nombreActual)) {
                u.setNombre(nuevoNombre);
                LOGGER.log(Level.INFO, "Actualizando usuario: {0} -> {1}", new Object[]{nombreActual, nuevoNombre});
                return true;
            }
        }
        LOGGER.log(Level.WARNING, "Usuario no encontrado: {0}", nombreActual);
        return false;
    }

    public boolean existeUsuario(String nombre) {
        if (nombre == null) {
            return false;
        }
        for (Usuario u : usuarios) {
            if (u.getNombre().equals(nombre)) {
                return true;
            }
        }
        return false;
    }

    public List<Usuario> listarUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }
}
