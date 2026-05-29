package proyecto;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SistemaUsuarios {

    private static final Logger LOGGER = Logger.getLogger(SistemaUsuarios.class.getName());
    private static final UsuarioService USUARIO_SERVICE = new UsuarioService();
    private static final int MAX_NOMBRE_LENGTH = 30;
    static {
        java.util.logging.Logger rootLogger = java.util.logging.Logger.getLogger("");
        rootLogger.setLevel(Level.INFO);
    }

    public static void main(String[] args) {

        boolean continuar = true;

        try (Scanner scanner = new Scanner(System.in)) {

            while (continuar) {

                mostrarMenu();

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {

                    case 1 -> registrarUsuario(scanner);

                    case 2 -> eliminarUsuario(scanner);

                    case 3 -> actualizarUsuario(scanner);

                    case 4 -> {
                        LOGGER.info("Saliendo del sistema...");
                        continuar = false;
                    }

                    case 5 -> listarUsuarios();

                    default -> LOGGER.warning("Opción inválida.");
                }

                LOGGER.info("");
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Ocurrió un error", e);
        }
    }

    /**
     * Muestra el menú principal.
     */
    public static void mostrarMenu() {

        LOGGER.info("===== SISTEMA DE GESTIÓN DE USUARIOS =====");
        LOGGER.info("1. Registrar usuario");
        LOGGER.info("2. Eliminar usuario");
        LOGGER.info("3. Actualizar usuario");
        LOGGER.info("4. Salir");
        LOGGER.info("5. Listar usuarios");
        LOGGER.info("Seleccione una opción: ");
    }

    /**
     * Método para registrar usuarios.
     */
    public static void registrarUsuario(Scanner scanner) {

        boolean registrado = false;
        while (!registrado) {
            LOGGER.log(Level.INFO, "Digite el nombre del usuario (máx {0} caracteres): ", MAX_NOMBRE_LENGTH);
            String nombreUsuario = scanner.nextLine();
            String nombreTrim = nombreUsuario == null ? "" : nombreUsuario.trim();

            String error = validarNombreRegistro(nombreTrim);
            if (error == null) {
                int length = contarCaracteres(nombreTrim);
                int restantes = MAX_NOMBRE_LENGTH - length;
                if (restantes > 0) {
                    LOGGER.log(Level.INFO, "Quedan {0} caracteres.", restantes);
                } else {
                    LOGGER.info("Has alcanzado el límite máximo de caracteres.");
                }

                USUARIO_SERVICE.guardarUsuario(nombreTrim);
                registrado = true;
            } else {
                LOGGER.warning(error);
            }
        }
    }

    /**
     * Método para eliminar usuarios.
     */
    public static void eliminarUsuario(Scanner scanner) {

        LOGGER.info("Digite el usuario a eliminar: ");
        String usuario = scanner.nextLine();

        if (usuario == null || usuario.trim().isEmpty()) {

            LOGGER.warning("Error: debe ingresar un usuario válido.");
            return;
        }

        boolean eliminado = USUARIO_SERVICE.eliminarUsuario(usuario);
        if (eliminado) {
            LOGGER.info("Usuario eliminado correctamente.");
        }
    }

    /**
     * Método para actualizar usuarios.
     */
    public static void actualizarUsuario(Scanner scanner) {

        LOGGER.info("Digite el usuario a actualizar: ");
        String usuario = scanner.nextLine();

        if (usuario == null || usuario.trim().isEmpty()) {

            LOGGER.warning("Error: debe ingresar un usuario válido.");
            return;
        }

        String usuarioTrim = usuario.trim();
        if (!USUARIO_SERVICE.existeUsuario(usuarioTrim)) {
            LOGGER.log(Level.WARNING, "Usuario no encontrado: {0}", usuarioTrim);
            return;
        }

        // Pedir nuevo nombre y validar longitud
        while (true) {
            LOGGER.log(Level.INFO, "Digite el nuevo nombre del usuario (máx {0} caracteres): ", MAX_NOMBRE_LENGTH);
            String nuevoNombre = scanner.nextLine();
            String nuevoTrim = nuevoNombre == null ? "" : nuevoNombre.trim();

            String error = validarNuevoNombre(nuevoTrim, usuarioTrim);
            if (error == null) {
                boolean actualizado = USUARIO_SERVICE.actualizarUsuario(usuarioTrim, nuevoTrim);
                if (actualizado) {
                    LOGGER.info("Usuario actualizado correctamente.");
                }
                return;
            } else {
                LOGGER.warning(error);
            }
        }
    }

    /**
     * Muestra la lista de usuarios registrados.
     */
    public static void listarUsuarios() {
        var usuarios = USUARIO_SERVICE.listarUsuarios();
        if (usuarios.isEmpty()) {
            LOGGER.info("No hay usuarios registrados.");
            return;
        }

        LOGGER.info("Listado de usuarios:");
        for (Usuario u : usuarios) {
            LOGGER.log(Level.INFO, "Usuario: {0}", u);
        }
    }

    // --- Métodos auxiliares para validaciones de nombre ---
    private static boolean estaVacio(String nombre) {
        return nombre == null || nombre.trim().isEmpty();
    }

    private static int contarCaracteres(String s) {
        if (s == null) return 0;
        return s.codePointCount(0, s.length());
    }

    private static boolean excedeLongitud(String nombre) {
        return contarCaracteres(nombre) > MAX_NOMBRE_LENGTH;
    }

    private static boolean existeOtroUsuario(String nuevo, String actual) {
        return !nuevo.equals(actual) && USUARIO_SERVICE.existeUsuario(nuevo);
    }

    private static String validarNombreRegistro(String nombreTrim) {
        if (estaVacio(nombreTrim)) {
            return "Error: el nombre no puede estar vacío.";
        }
        if (excedeLongitud(nombreTrim)) {
            int length = contarCaracteres(nombreTrim);
            return String.format("Error: el nombre tiene %d caracteres y no puede superar %d.", length, MAX_NOMBRE_LENGTH);
        }
        return null;
    }

    private static String validarNuevoNombre(String nuevoTrim, String usuarioActual) {
        if (estaVacio(nuevoTrim)) {
            return "Error: el nuevo nombre no puede estar vacío.";
        }
        if (excedeLongitud(nuevoTrim)) {
            int length = contarCaracteres(nuevoTrim);
            return String.format("Error: el nuevo nombre tiene %d caracteres y no puede superar %d.", length, MAX_NOMBRE_LENGTH);
        }
        if (existeOtroUsuario(nuevoTrim, usuarioActual)) {
            return String.format("Error: ya existe un usuario con el nombre %s.", nuevoTrim);
        }
        return null;
    }
}
