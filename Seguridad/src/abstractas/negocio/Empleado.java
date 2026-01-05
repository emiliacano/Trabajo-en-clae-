package abstractas.negocio;

import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String cedula;
    private String nombre;
    private List<MetodoAutenticacion> autenticaciones;

    public Empleado(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
        autenticaciones = new ArrayList<>();
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public List<MetodoAutenticacion> getAutenticaciones() {
        return autenticaciones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void agregarAutenticacion(MetodoAutenticacion ma) {
        autenticaciones.add(ma);
    }

    public int contarAutenticacionesToken() {
        int cont = 0;
        for (MetodoAutenticacion ma: autenticaciones) {
            if (ma instanceof TokenSeguridad)
                cont ++;
        }
        return cont;
    }

    public int contarAutenticacionesHuella() {
        int cont = 0;
        for (MetodoAutenticacion ma: autenticaciones) {
            if (ma instanceof HuellaDigital)
                cont ++;
        }
        return cont;
    }

    public int contarAutenticacionesFacial() {
        int cont = 0;
        for (MetodoAutenticacion ma: autenticaciones) {
            if (ma instanceof ReconocimientoFacial)
                cont ++;
        }
        return cont;
    }

    public boolean autenticar(String dato, String tipo) {
        boolean resultado = false;

        for (MetodoAutenticacion ma: autenticaciones) {
            if (tipo.equalsIgnoreCase("huella digital")) {
                if (ma instanceof HuellaDigital)
                    if (ma.autenticar(dato)){
                        resultado = true;
                        break;
                    }
            }else if (tipo.equalsIgnoreCase("reconocimiento facial")) {
                if (ma instanceof ReconocimientoFacial)
                    if (ma.autenticar(dato)){
                        resultado = true;
                        break;
                    }
            }else
                return ma.autenticar(dato);
        }
        return resultado;
    }

    public String autenticacionesUmbral(int umbral) {
        String metodos = "";
        for (MetodoAutenticacion ma: autenticaciones) {
            if (ma.getNivelSeguridad() > umbral)
                metodos += ma.getTipo() + "\n";
        }
        return metodos;
    }

    public boolean autenticar(String cedula, String tipo, String valor) {
        if (cedula == null || !cedula.equals(this.cedula)) {
            return false;
        }

        for (MetodoAutenticacion ma : autenticaciones) {
            if (ma.getTipo().equalsIgnoreCase(tipo)) {
                return ma.autenticar(valor);
            }
        }

        return false;
    }

}
