package interfaz;

import negocio.Motocicleta;
import negocio.Propietario;
import negocio.Vehiculo;
import util.Utilitario;

import java.util.List;
import java.util.Scanner;

public class MainV {
    public static void main(String[] args) {

        Utilitario u = new Utilitario();
        Scanner sc =  new Scanner(System.in);
        String cedula,nombre,telefono;
        String marca, modelo, tipo,traccion;
        int anio;
        double altura;
        String encendido;
        int opc;
        do {
            u.menu();
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {
                case 1:{
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese Nombre");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese telefono");
                    telefono = sc.nextLine();
                    u.agregarDuenio(cedula,nombre,telefono);
                }break;

                case 2:{
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarDuenio (cedula);
                    if (p != null){
                        System.out.println("Ingrese Marca");
                        marca = sc.nextLine();
                        System.out.println("Ingrese Modelo");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese Tipo");
                        tipo = sc.nextLine();
                        System.out.println("Ingrese anio");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese Traccion");
                        traccion = sc.nextLine();
                        u.agregarAutomovil(marca, modelo, anio, p, tipo, traccion);

                    }else{
                        System.out.println(" Propietario no existe por favor registrar");
                    }
                }break;

                case 3:{
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarDuenio (cedula);
                    if (p != null){
                        System.out.println("Ingrese Marca");
                        marca = sc.nextLine();
                        System.out.println("Ingrese Modelo");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese anio");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese altura");
                        altura = Double.parseDouble(sc.nextLine());
                        System.out.println("Ingrese encendido");
                        encendido = sc.nextLine();
                        u.agregarMotocicleta(marca, modelo, anio, p, altura, encendido);

                    }else{
                        System.out.println(" Propietario no existe por favor registrar");
                    }
                }break;

                case 4:{
                    System.out.println("Lista propietarios");
                    System.out.println(u.listarPropietarios());
                    System.out.println("Lista vehiculos");
                    System.out.println(u.listarVehiculos());
                }break;

                case 5:{
                    System.out.println("Ingrese marca vehiculo");
                    marca = sc.nextLine();
                    List<Vehiculo> lista = u.buscarVehiculosMarca(marca);

                    if (lista.isEmpty()) {
                        System.out.println("No se encontraron vehículos de la marca: " + marca);
                    } else {
                        System.out.println("Vehiculos de marca ");
                        for (Vehiculo v : lista) {
                            System.out.println(v);
                        }
                    }
                }break;

                case 6:{
                    System.out.println(u.listarAutomoviles());
                }break;

                case 7:{
                    System.out.println(u.listarMotos());
                }break;

                case 8:{
                    System.out.printf("Ingrese marca de la moto");
                    marca = sc.nextLine();

                    System.out.println(u.buscarMotoMarca(marca));
                }break;

                case 9:{
                    System.out.println("Ingrese Marca");
                    marca = sc.nextLine();
                    System.out.println("Ingrese anio");
                    anio = Integer.parseInt(sc.nextLine());
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int valor = u.matricular(marca, anio, cedula);

                    if (valor != 0) {
                        System.out.println("La matricula de su vehiculo es: " + valor);
                    }
                    else
                        System.out.println("No se pudo matricular el vehiculo");
                }break;

                case 10:{
                    System.out.println("Gracias por usar el programa");
                }break;

                default: System.out.println("Opcion no valida");
            }
        } while (opc != 10);
    }
}