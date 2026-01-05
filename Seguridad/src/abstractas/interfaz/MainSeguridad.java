package abstractas.interfaz;

import abstractas.utilitario.Util;

import java.util.Scanner;

public class MainSeguridad {
    public static void main(String[] args) {

        Util u = new Util();
        Scanner sc = new Scanner(System.in);

        String cedula, nombre;
        int nivelSeguridad;
        String patronToken, rostro, patronHuella;
        int umbral;
        String tipo, valor;
        int opc;

        do {
            u.menu();
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {

                case 1: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese Nombre");
                    nombre = sc.nextLine();
                    u.agregarEmpleado(cedula, nombre);
                } break;

                case 2: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int indice = u.buscarEmpleado(cedula);
                    if (indice != -1) {
                        System.out.println("Ingrese nivel de seguridad");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese patron token");
                        patronToken = sc.nextLine();
                        u.agregarAutenticacionToken(cedula, nivelSeguridad, patronToken);
                    } else {
                        System.out.println("Empleado no existe por favor registrar");
                    }
                } break;

                case 3: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int indice = u.buscarEmpleado(cedula);
                    if (indice != -1) {
                        System.out.println("Ingrese nivel de seguridad");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese rostro (mapa/valor)");
                        rostro = sc.nextLine();
                        u.agregarAutenticacionFacial(cedula, nivelSeguridad, rostro);
                    } else {
                        System.out.println("Empleado no existe por favor registrar");
                    }
                } break;

                case 4: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int indice = u.buscarEmpleado(cedula);
                    if (indice != -1) {
                        System.out.println("Ingrese nivel de seguridad");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                        System.out.println("Ingrese patron de huella");
                        patronHuella = sc.nextLine();
                        u.agregarAutenticacionHuella(cedula, nivelSeguridad, patronHuella);
                    } else {
                        System.out.println("Empleado no existe por favor registrar");
                    }
                } break;

                case 5: {
                    System.out.println("Datos de empleados (todos)");
                    System.out.println(u.listarEmpleados());
                } break;

                case 6: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    String datos = u.mostrarEmpleado(cedula);
                    if (datos == null || datos.isEmpty()) {
                        System.out.println("Empleado no existe");
                    } else {
                        System.out.println(datos);
                    }
                } break;

                case 7: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int total = u.totalMetodosAutenticacionEmpleado(cedula);
                    if (total != -1) {
                        System.out.println("Total metodos de autenticacion del empleado: " + total);
                    } else {
                        System.out.println("Empleado no existe");
                    }
                } break;

                case 8: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int total = u.contarAutenticacionesHuellas(cedula);
                    if (total != -1) {
                        System.out.println("Total metodos Huella del empleado: " + total);
                    } else {
                        System.out.println("Empleado no existe");
                    }
                } break;

                case 9: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int total = u.contarAutenticacionesToken(cedula);
                    if (total != -1) {
                        System.out.println("Total metodos Token del empleado: " + total);
                    } else {
                        System.out.println("Empleado no existe");
                    }
                } break;

                case 10: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();

                    int total = u.contarAutenticacionesFacial(cedula);
                    if (total != -1) {
                        System.out.println("Total metodos Facial del empleado: " + total);
                    } else {
                        System.out.println("Empleado no existe");
                    }
                } break;

                case 11: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese umbral");
                    umbral = Integer.parseInt(sc.nextLine());

                    String metodos = u.metodosAutenticacionMayorUmbral(cedula, umbral);

                    if (metodos == null || metodos.isEmpty()) {
                        System.out.println("No existen metodos con nivel mayor al umbral o el empleado no existe");
                    } else {
                        System.out.println("Metodos con nivel mayor al umbral:");
                        System.out.println(metodos);
                    }
                } break;

                case 12: {
                    System.out.println("Ingrese Cedula");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese Tipo (Huella Digital / Reconocimiento Facial / Token Seguridad)");
                    tipo = sc.nextLine();
                    System.out.println("Ingrese Valor");
                    valor = sc.nextLine();

                    boolean ok = u.autenticarEmpleado(cedula, tipo, valor);

                    if (ok) {
                        System.out.println("Autenticacion exitosa");
                    } else {
                        System.out.println("Autenticacion fallida");
                    }
                } break;

                case 13: {
                    System.out.println("Saliendo del programa...");
                } break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opc != 13);
    }
}
