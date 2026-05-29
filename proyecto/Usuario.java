package proyecto;

public class Usuario {

    private String nombre;
    private final String tipo;
    private final String estado;

    public Usuario(String nombre, String tipo, String estado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return nombre + " (" + tipo + ", " + estado + ")";
    }
}
