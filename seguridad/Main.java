package seguridad;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Utilitario u = new Utilitario();
        Scanner sc = new Scanner(System.in);

        String cedula, nombre, huella, token;
        int lvlsSeguridad, opc = 0;

        do {
            try {
                System.out.println("1. Agregar empleado");
                System.out.println("2. Agregar autenticacion huella");
                System.out.println("3. Agregar autenticacion token");
                System.out.println("4. Salir");
                opc = Integer.parseInt(sc.nextLine());

                switch (opc) {
                    case 1:
                        System.out.print("Cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Nombre: ");
                        nombre = sc.nextLine();
                        u.agregarEmpleado(cedula, nombre);
                        break;
                    case 2:
                        System.out.print("Cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Huella: ");
                        huella = sc.nextLine();
                        System.out.print("Nivel seguridad: ");
                        lvlsSeguridad = Integer.parseInt(sc.nextLine());
                        u.agregarAutenticacionHuella(cedula, huella, lvlsSeguridad);
                        break;
                    case 3:
                        System.out.print("Cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Token: ");
                        token = sc.nextLine();
                        System.out.print("Nivel seguridad: ");
                        lvlsSeguridad = Integer.parseInt(sc.nextLine());
                        u.agregarAutenticacionToken(cedula, token, lvlsSeguridad);
                        break;
                    case 4:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido.");
                opc = 0;
            } catch (Exception e) {
                System.out.println("Error general: " + e.getMessage());
                opc = 0;
            }
        } while (opc != 4);
    }
}