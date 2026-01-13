package persona;

import java.util.ArrayList;
import java.util.List;

public class Utilitario {

    private List<Persona> listaPersonas;

    public Utilitario() {
        listaPersonas = new ArrayList<>();
    }

    // ================= AGREGAR =================

    public void agregarAlumnoPregrado(String nombre, String cedula, String universidad, String carrera) {

        if (nombre == null || cedula == null || universidad == null || carrera == null) {
            System.out.println("Datos inválidos. No se pudo agregar el alumno.");
            return;
        }

        if (buscarPersona(cedula) != null) {
            System.out.println("Ya existe una persona con esa cédula.");
            return;
        }

        AlumnoPregrado ap = new AlumnoPregrado(nombre, cedula, universidad, carrera);
        listaPersonas.add(ap);
        System.out.println("Alumno Pregrado agregado correctamente.");
    }

    public void agregarAlumnoMagister(String nombre, String cedula, String universidad, String tesis) {

        if (nombre == null || cedula == null || universidad == null || tesis == null) {
            System.out.println("Datos inválidos. No se pudo agregar el alumno.");
            return;
        }

        if (buscarPersona(cedula) != null) {
            System.out.println("Ya existe una persona con esa cédula.");
            return;
        }

        AlumnoMagister am = new AlumnoMagister(nombre, cedula, universidad, tesis);
        listaPersonas.add(am);
        System.out.println("Alumno Magíster agregado correctamente.");
    }

    public void agregarProfesorHora(String nombre, String cedula, String especialidad, int horas) {

        if (nombre == null || cedula == null || especialidad == null) {
            System.out.println("Datos inválidos. No se pudo agregar el profesor.");
            return;
        }

        if (horas <= 0) {
            System.out.println("Las horas deben ser mayores a 0.");
            return;
        }

        if (buscarPersona(cedula) != null) {
            System.out.println("Ya existe una persona con esa cédula.");
            return;
        }

        ProfesorHora ph = new ProfesorHora(nombre, cedula, especialidad, horas);
        listaPersonas.add(ph);
        System.out.println("Profesor por hora agregado correctamente.");
    }

    // ================= BUSCAR =================

    private Persona buscarPersona(String cedula) {
        for (Persona p : listaPersonas) {
            if (p.getCedula().equals(cedula)) {
                return p;
            }
        }
        return null;
    }

    // ================= LISTAR =================

    public void listarAlumnosPregrado() {
        System.out.println("---- ALUMNOS PREGRADO ----");
        boolean hay = false;

        for (Persona p : listaPersonas) {
            if (p instanceof AlumnoPregrado) {
                System.out.println(p);
                System.out.println("----------------");
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay alumnos pregrado.");
        }
    }

    public void listarAlumnosMagister() {
        System.out.println("---- ALUMNOS MAGÍSTER ----");
        boolean hay = false;

        for (Persona p : listaPersonas) {
            if (p instanceof AlumnoMagister) {
                System.out.println(p);
                System.out.println("----------------");
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay alumnos magíster.");
        }
    }

    public void listarProfesores() {
        System.out.println("---- PROFESORES POR HORA ----");
        boolean hay = false;

        for (Persona p : listaPersonas) {
            if (p instanceof ProfesorHora) {
                ProfesorHora ph = (ProfesorHora) p;
                System.out.println(ph);
                System.out.println("Sueldo: $" + (ph.getHoras() * 20));
                System.out.println("----------------");
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("No hay profesores.");
        }
    }

    public void listarTodos() {
        System.out.println("---- LISTADO GENERAL ----");

        if (listaPersonas.isEmpty()) {
            System.out.println("No hay personas registradas.");
            return;
        }

        for (Persona p : listaPersonas) {
            System.out.println(p);
            System.out.println("----------------");
        }
    }


    public void menu() {
        System.out.println("\n----- MENU -----");
        System.out.println("1. Listar todos");
        System.out.println("2. Agregar Alumno Pregrado");
        System.out.println("3. Agregar Alumno Magíster");
        System.out.println("4. Agregar Profesor Hora");
        System.out.println("5. Listar Alumnos Pregrado");
        System.out.println("6. Listar Alumnos Magíster");
        System.out.println("7. Listar Profesores");
        System.out.println("8. Salir");
        System.out.print("Ingrese opción: ");
    }
}
