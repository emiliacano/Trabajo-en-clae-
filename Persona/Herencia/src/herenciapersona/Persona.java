package herenciapersona;

public class Persona {
    private String cedula;
    private String nombre;

    public Persona(String cedula, String nombre) {
        System.out.println("Constructor de Persona");
        this.cedula = cedula;
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "\nCedula: " + cedula + "\nNombre: " + nombre;
    }
}
