package modelo;

public class Usuario {
    private String nombre;
    private String cargo;

    public Usuario(String nombre, String cargo) {
        setNombre(nombre);
        setCargo(cargo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException("El cargo del usuario no puede estar vacío.");
        }
        this.cargo = cargo.trim();
    }
}
