package vehiculos.util.interfaz;

import vehiculos.util.negocio.Propietario;
import vehiculos.util.negocio.Vehiculo;
import vehiculos.util.Utilitario;

import java.util.*;

public class MainSistemaVehiculos {
    public static void main(String[] args) {
        Utilitario u = new Utilitario();
        Scanner sc = new Scanner(System.in);

        //Auto
        String marca, modelo, traccion, tipo;
        int anio;

        //Propietario
        String cedula, nombre, telefono;

        //Moto
        double altura;
        String arranque;

        int opc = 0;

        do {
            try {
                u.menu();
                opc = Integer.parseInt(sc.nextLine());

                switch (opc) {
                    case 1: {
                        System.out.println("Ingrese cedula: ");
                        cedula = sc.nextLine();
                        System.out.println("Ingrese nombre: ");
                        nombre = sc.nextLine();
                        System.out.println("Telefono: ");
                        telefono = sc.nextLine();
                        u.agregarPropietario(cedula, nombre, telefono);
                    } break;
                    case 2: {
                        System.out.println("Escriba la cedula del propietario al que le va a asignar un auto: ");
                        cedula = sc.nextLine();
                        Propietario p = u.buscarPropietario(cedula);
                        if (p != null) {
                            System.out.println("Ingrese marca: ");
                            marca = sc.nextLine();
                            System.out.println("Ingrese modelo: ");
                            modelo = sc.nextLine();
                            System.out.println("anio:");
                            anio = Integer.parseInt(sc.nextLine());
                            System.out.println("Ingrese traccion: ");
                            traccion = sc.nextLine();
                            System.out.println("Ingrese tipo: ");
                            tipo = sc.nextLine();
                            u.agregarAuto(marca, modelo, anio, p, traccion, tipo);
                        } else {
                            System.out.println("Propietario no encontrado.");
                        }
                    } break;
                    case 3: {
                        System.out.println("Escriba la cedula del propietario de la moto: ");
                        cedula = sc.nextLine();
                        Propietario p = u.buscarPropietario(cedula);
                        if (p != null) {
                            System.out.println("Ingrese marca: ");
                            marca = sc.nextLine();
                            System.out.println("Ingrese modelo: ");
                            modelo = sc.nextLine();
                            System.out.println("anio:");
                            anio = Integer.parseInt(sc.nextLine());
                            System.out.println("Ingrese altura: ");
                            altura = Double.parseDouble(sc.nextLine());
                            System.out.println("Ingrese arranque: ");
                            arranque = sc.nextLine();
                            u.agregarMoto(marca, modelo, anio, p, altura, arranque);
                        } else {
                            System.out.println("Propietario no encontrado.");
                        }
                    } break;
                    case 4: {
                        System.out.println("Ingrese la marca de vehiculos que quiere buscar: ");
                        marca = sc.nextLine();
                        List<Vehiculo> lista = u.buscarVehiciuloMarca(marca);
                        System.out.println(lista);
                    } break;
                    case 5: {
                        System.out.println(u.listarVehiculos());
                    } break;
                    case 6: {
                        System.out.println(u.listarPropietarios());
                    } break;
                    case 7: {
                        System.out.println(u.listarAutomiviles());
                    } break;
                    case 8: {
                        System.out.println("Ingrese la marca de la moto para buscar:");
                        marca = sc.nextLine();
                        System.out.println(u.listarNombreAnioArranqueMotoXMarca(marca));
                    } break;
                    case 9: {
                        System.out.println("Ingrese la cedula: ");
                        cedula = sc.nextLine();
                        System.out.println("ingrese la marca");
                        marca = sc.nextLine();
                        System.out.println("anio:");
                        anio = Integer.parseInt(sc.nextLine());
                        int valor = u.matricular(cedula, marca, anio);
                        if (valor != -1) {
                            System.out.println("Valor de matrícula: $" + valor);
                        } else {
                            System.out.println("Vehículo no encontrado. Verifica los datos.");
                        }
                    } break;
                    case 10: {
                        System.out.println("saliendo...");
                    } break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
                opc = 0;
            } catch (Exception e) {
                System.out.println("Error general: " + e.getMessage());
                opc = 0;
            }
        } while (opc != 10);
    }
}