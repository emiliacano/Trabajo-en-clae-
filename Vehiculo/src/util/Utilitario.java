package util;

import negocio.Automovil;
import negocio.Motocicleta;
import negocio.Propietario;
import negocio.Vehiculo;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Utilitario {
    private List<Propietario> propietarios;
    private List<Vehiculo> vehiculos;

    public  Utilitario (){
        propietarios = new ArrayList<>();
        vehiculos= new ArrayList<>();
    }

    public void agregarDuenio( String cedula, String nombre, String telefono){
        Propietario p = buscarDuenio (cedula);
        if (p == null){
            propietarios.add(new Propietario(cedula, nombre, telefono));
        }else {
            System.out.println("Cedula existente ingrese nueva");
        }
    }

    public void agregarAutomovil(String marca, String modelo, int anio, Propietario duenio, String tipo, String traccion) {
        vehiculos.add(new Automovil(marca, modelo, anio, duenio, tipo, traccion));
    }

    public void agregarMotocicleta(String marca, String modelo, int anio, Propietario duenio    , double altura, String encendido) {
        vehiculos.add(new Motocicleta(marca, modelo, anio, duenio, altura, encendido));
    }


    public List<Vehiculo> buscarVehiculosMarca(String marca) {
        List<Vehiculo> lista = new ArrayList<>();
        for (Vehiculo v: vehiculos) {
            if (v.getMarca().equals(marca)) {
                lista.add(v);
            }
        }
        return lista;
    }

    public String listarPropietarios(){
        String lista = "";
        for (Propietario p: propietarios){
            lista+= p;
            lista+="\n";
        }
        return lista;
    }

    public StringBuilder listarVehiculos(){
        StringBuilder sb= new StringBuilder();
        for (Vehiculo v: vehiculos){
            sb.append(v);
            sb.append("\n");
        }
        return sb;
    }

    public Propietario buscarDuenio(String cedula){
        for (Propietario p: propietarios){
            if(p.getCedula().equals(cedula)){
                return p;
            }
        }
        return   null;
    }

    public StringBuilder listarMotos(){
        StringBuilder sb= new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Motocicleta){
                sb.append(v);
                sb.append("\n");
            }
        }
        return sb;
    }

    public StringBuilder listarAutomoviles(){
        StringBuilder sb= new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Automovil){
                sb.append(v);
                sb.append("\n");
            }
        }
        return sb;
    }

    public StringBuilder buscarMotoMarca(String marca){
        StringBuilder sb= new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Motocicleta && v.getMarca().equalsIgnoreCase(marca)){
                Motocicleta m = (Motocicleta) v;
                sb.append("Modelo: " + m.getModelo());
                sb.append("Año: " + m.getAnio());
                sb.append("Encendido: " + m.getEncendido());
                sb.append("\n");
            }
        }
        return sb;
    }

    public int matricular(String marca, int anio, String cedula) {
        for (Vehiculo v: vehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca) && v.getAnio()==anio && v.getPropietario().getCedula().equals(cedula)) {
                return v.matricular();
            }
        }
        return 0;
    }

    public void menu() {

        System.out.println("Menu Sistema");
        System.out.println("1.Ingresar propietarios");
        System.out.println("2.Agregar Automovil");
        System.out.println("3.Agregar Motocicleta");
        System.out.println("4.Mostrar Vehiculos");
        System.out.println("5.Buscar Vehiculos por marca");
        System.out.println("6.Mostrar automoviles");
        System.out.println("7.Mostrar motocicletas");
        System.out.println("8.Mostrar detalles moto");
        //modelo, año, encendido, por marca
        System.out.println("9.Matricular vehiculo");
        System.out.println("10.Salir");
        System.out.println("Ingrese una opcion: ");
    }
}