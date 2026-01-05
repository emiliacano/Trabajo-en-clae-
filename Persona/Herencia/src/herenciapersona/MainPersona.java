package herenciapersona;

import java.util.*;

public class MainPersona {
    public static void main(String[] args) {
        List<Persona> listado = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        String cedula;
        String nombre;
        String especialidad;
        int horas;
        String universidad;
        String carrera;
        String tesis;

        int opc;

        do {
            menu();
            opc = Integer.parseInt(sc.nextLine());
            switch (opc) {
                case 1: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la tesis");
                    tesis = sc.nextLine();
                    listado.add(new AlumnoMagister(cedula, nombre, universidad, tesis));
                } break;

                case 2: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la universidad");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la carrera");
                    carrera = sc.nextLine();
                    listado.add(new AlumnoPregrado(cedula, nombre, universidad, carrera));
                } break;

                case 3: {
                    System.out.println("Ingrese la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese la especialidad");
                    especialidad = sc.nextLine();
                    System.out.println("Ingrese las horas");
                    horas = Integer.parseInt(sc.nextLine());
                    listado.add(new ProfesorHora(cedula, nombre, especialidad, horas));
                } break;

                case 4: {
                    for (Persona p: listado) {
                        System.out.println(p);
                    }
                } break;

                case 5: {
                    System.out.println(listarAlumnosMagister(listado));
                } break;

                case 6: {
                    System.out.println(listarAlumnosPregrado(listado));
                } break;

                case 7: {
                    System.out.println("Ingrese la cantidad de horas: ");
                    int h;
                    h = Integer.parseInt(sc.nextLine());
                    System.out.println(mostrarProfesorHora(listado, h));
                } break;

                case 8: {
                    System.out.println("Saliendo del programa...");
                } break;

                default: {
                    System.out.println("ERROR. Opcion no valida");
                }
            }


        } while (opc != 8);

    }

    public static StringBuilder listarAlumnosMagister(List<Persona> listado){
        StringBuilder sb = new StringBuilder();
        for (Persona p: listado){
            if (p instanceof AlumnoMagister){
                sb.append(p);
                sb.append("\n");
            }
        }
        return sb;
    }

    public static StringBuilder listarAlumnosPregrado(List<Persona> listado){
        StringBuilder sb = new StringBuilder();
        for (Persona p: listado){
            if (p instanceof AlumnoPregrado){
                sb.append(p);
                sb.append("\n");
            }
        }
        return sb;
    }

    public static StringBuilder mostrarProfesorHora(List<Persona> listado, int hora){
        StringBuilder sb = new StringBuilder();
        for (Persona p: listado){
            if (p instanceof ProfesorHora && ((ProfesorHora) p).getHoras() == hora){
                ProfesorHora ph = (ProfesorHora) p;
                sb.append("Cedula: " + ph.getCedula());
                sb.append("Nombre: " + ph.getNombre());
                sb.append("Especialidad: " + ph.getEspecialidad());
                sb.append("\n");
            }
        }
        return sb;
    }

    static void menu() {
        System.out.println("1. Ingrese Alumno Magister");
        System.out.println("2. Ingrese Alumno Pregrado");
        System.out.println("3. Ingrese Profesor Hora");
        System.out.println("4. Mostrar Listado");
        System.out.println("5. Mostrar Alumnos Magister");
        System.out.println("6. Mostrar Alumnos Pregrado");
        System.out.println("7. Mostrar Detalles Profesor");
        //Cedula, nombre, sueldo
        System.out.println("8. Salir");
        System.out.println("Ingrese una opcion: ");
    }
}
