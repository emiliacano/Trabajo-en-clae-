package abstractas.utilitario;

import abstractas.negocio.Empleado;
import abstractas.negocio.HuellaDigital;
import abstractas.negocio.ReconocimientoFacial;
import abstractas.negocio.TokenSeguridad;

import java.util.ArrayList;
import java.util.List;

public class Util {
    private List<Empleado> empleados;

    public Util(){
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(String cedula, String nombre) {
        int indice = buscarEmpleado(cedula);
        if (indice == -1)
            empleados.add(new Empleado(cedula, nombre));
        else
            System.out.println("El empleado ya existe");
    }

    public int buscarEmpleado(String cedula) {
        for(int i = 0; i < empleados.size(); i++){
            if (empleados.get(i).getCedula().equals(cedula))
                return i;
        }
        return -1;
    }

    public void agregarAutenticacionHuella(String cedula, int nivelSeguridad, String patronHuella) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            empleados.get(indice).agregarAutenticacion(new HuellaDigital(nivelSeguridad, patronHuella));
        else
            System.out.println("El empleado ya existe");
    }

    public void agregarAutenticacionFacial(String cedula, int nivelSeguridad, String rostro) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            empleados.get(indice).agregarAutenticacion(new ReconocimientoFacial(nivelSeguridad, rostro));
        else
            System.out.println("El empleado ya existe");
    }

    public void agregarAutenticacionToken(String cedula, int nivelSeguridad, String patronToken) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            empleados.get(indice).agregarAutenticacion(new TokenSeguridad(nivelSeguridad, patronToken));
        else
            System.out.println("El empleado ya existe");
    }

    public int contarAutenticacionesHuellas(String cedula) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).contarAutenticacionesHuella();
        else
            System.out.println("El empleado ya existe");
        return -1;
    }

    public int contarAutenticacionesFacial(String cedula) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).contarAutenticacionesFacial();
        else
            System.out.println("El empleado ya existe");
        return -1;
    }

    public int contarAutenticacionesToken(String cedula) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).contarAutenticacionesToken();
        else
            System.out.println("El empleado ya existe");
        return -1;
    }

    public String metodosAutenticacionMayorUmbral(String cedula, int umbral) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).autenticacionesUmbral(umbral);
        else
            System.out.println("El empleado ya existe");
        return null;
    }

    public String listarEmpleados() {
        if (empleados.isEmpty()) return "No hay empleados registrados.";

        String salida = "";
        for (Empleado e : empleados) {
            salida += "Cedula: " + e.getCedula() + "\n";
            salida += "Nombre: " + e.getNombre() + "\n";
            salida += "Total metodos autenticacion: " + e.getAutenticaciones().size() + "\n";
            salida += "Huellas: " + e.contarAutenticacionesHuella() + "\n";
            salida += "Tokens: " + e.contarAutenticacionesToken() + "\n";
            salida += "Facial: " + e.contarAutenticacionesFacial() + "\n";
            salida += "------------------------------\n";
        }
        return salida;
    }

    public String mostrarEmpleado(String cedula) {
        int indice = buscarEmpleado(cedula);
        if (indice == -1) return null;

        Empleado e = empleados.get(indice);
        String salida = "";
        salida += "Cedula: " + e.getCedula() + "\n";
        salida += "Nombre: " + e.getNombre() + "\n";
        salida += "Total metodos autenticacion: " + e.getAutenticaciones().size() + "\n";
        salida += "Huellas: " + e.contarAutenticacionesHuella() + "\n";
        salida += "Tokens: " + e.contarAutenticacionesToken() + "\n";
        salida += "Facial: " + e.contarAutenticacionesFacial() + "\n";
        return salida;
    }

    public int totalMetodosAutenticacionEmpleado(String cedula) {
        int indice = buscarEmpleado(cedula);
        if (indice == -1) return -1;
        return empleados.get(indice).getAutenticaciones().size();
    }

    public boolean autenticarEmpleado(String cedula, String tipo, String valor) {
        int indice = buscarEmpleado(cedula);
        if (indice == -1) return false;
        return empleados.get(indice).autenticar(cedula, tipo, valor);
    }

    public void menu() {
        System.out.println("----- MENU SISTEMA SEGURIDAD -----");
        System.out.println("1. Agregar empleado");
        System.out.println("2. Agregar token seguridad");
        System.out.println("3. Agregar reconocimiento facial");
        System.out.println("4. Agregar huella digital");
        System.out.println("5. Mostrar datos de empleados (todos)");
        System.out.println("6. Buscar empleado y mostrar datos");
        System.out.println("7. Total metodos autenticacion empleado");
        System.out.println("8. Total metodos huella empleado");
        System.out.println("9. Total metodos token empleado");
        System.out.println("10. Total metodos facial empleado");
        System.out.println("11. Metodos mayor a umbral de empleado");
        System.out.println("12. Autenticar empleado");
        System.out.println("13. Salir");
        System.out.println("Ingrese opcion: ");
    }
}
