package persona;

import java.util.Scanner;

public class MainPersonas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Utilitario u = new Utilitario();

        int opc = 0;
        String nom, universidad, carrera, cedula, tesis, especialidad;
        int horas;

        do {
            try {
                u.menu();
                opc = Integer.parseInt(sc.nextLine());

                switch (opc) {
                    case 1:
                        u.listarTodos();
                        break;
                    case 2:
                        System.out.print("Nombre: "); nom = sc.nextLine();
                        System.out.print("Cédula: "); cedula = sc.nextLine();
                        System.out.print("Universidad: "); universidad = sc.nextLine();
                        System.out.print("Carrera: "); carrera = sc.nextLine();
                        // Try-catch agregado para excepciones de validación
                        try {
                            u.agregarAlumnoPregrado(nom, cedula, universidad, carrera);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error en agregar Alumno Pregrado: " + e.getMessage());
                        }
                        break;
                    case 3:
                        System.out.print("Nombre: "); nom = sc.nextLine();
                        System.out.print("Cédula: "); cedula = sc.nextLine();
                        System.out.print("Universidad: "); universidad = sc.nextLine();
                        System.out.print("Tesis: "); tesis = sc.nextLine();
                        try {
                            u.agregarAlumnoMagister(nom, cedula, universidad, tesis);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error en agregar Alumno Magíster: " + e.getMessage());
                        }
                        break;
                    case 4:
                        System.out.print("Nombre: "); nom = sc.nextLine();
                        System.out.print("Cédula: "); cedula = sc.nextLine();
                        System.out.print("Especialidad: "); especialidad = sc.nextLine();
                        System.out.print("Horas: "); horas = Integer.parseInt(sc.nextLine());
                        try {
                            u.agregarProfesorHora(nom, cedula, especialidad, horas);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error en agregar Profesor Hora: " + e.getMessage());
                        }
                        break;
                    case 5: u.listarAlumnosPregrado(); break;
                    case 6: u.listarAlumnosMagister(); break;
                    case 7: u.listarProfesores(); break;
                    case 8: System.out.println("Saliendo..."); break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido para la opción o horas.");
                opc = 0;
            } catch (Exception e) {
                System.out.println("Error general: " + e.getMessage());
                opc = 0;
            }
        } while (opc != 8);
    }
}