package interfaz;

import negocio.Propietario;
import negocio.Vehiculo;
import util.Utilitario;

import java.util.Properties;
import java.util.*;


public class    MainSistemaVehiculos {
    public static void main(String[] args) {
        Utilitario u=new Utilitario();
        Scanner sc= new Scanner(System.in);

        //Auto
        String marca, modelo,  traccion, tipo;
        int anio;

        //Propietario
        String cedula, nombre, telefono;

        //Moto
        double altura;
        String arranque;

        int opc=0;

        do {
            u.menu();
            opc= sc.nextInt();
            sc.nextLine(); // Envoltorio para consumir el newline después de nextInt()
            switch (opc){
                case 1:{
                    System.out.println("Ingrese cedula: ");
                    cedula= sc.nextLine();
                    System.out.println("Ingrese nombre: ");
                    nombre= sc.nextLine();
                    System.out.println("Telefono: ");
                    telefono=sc.nextLine();
                    u.agregarPropietario(cedula,nombre,telefono);
                }break;
                case 2:{
                    System.out.println("Escriba la cedula del propietario al que le va a asignar un auto: ");
                    cedula= sc.nextLine();
                    Propietario p= u.buscarPropietario(cedula);
                    u.buscarPropietario(cedula);
                    if(p!=null){
                        System.out.println("Ingrese marca: ");
                        marca= sc.nextLine();
                        System.out.println("Ingrese modelo: ");
                        modelo= sc.nextLine();
                        System.out.println("anio:");
                        anio=Integer.parseInt(sc.nextLine()); // Envoltorio para consumir el newline después de nextInt()
                        System.out.println("Ingrese traccion: ");
                        traccion= sc.nextLine();
                        System.out.println("Ingrese tipo: ");
                        tipo=sc.nextLine();

                        u.agregarAuto(marca,modelo,anio,p,traccion,tipo);
                    }else {
                        System.out.println("Ya esta asignado");
                    }
                }break;
                case 3:{
                    System.out.println("Escriba la cedula del propietario de la moto: ");
                    cedula= sc.nextLine();
                    Propietario p= u.buscarPropietario(cedula);
                    u.buscarPropietario(cedula);
                    if(p!=null){
                        System.out.println("Ingrese marca: ");
                        marca= sc.nextLine();
                        System.out.println("Ingrese modelo: ");
                        modelo= sc.nextLine();
                        System.out.println("anio:");
                        anio=Integer.parseInt(sc.nextLine()); // Envoltorio para consumir el newline después de nextInt()
                        System.out.println("Ingrese altura: \n");
                        altura= sc.nextDouble();
                        sc.nextLine(); // Envoltorio para consumir el newline después de nextDouble()
                        System.out.println("Ingrese arranque\n: ");
                        arranque=sc.nextLine();

                        u.agregarMoto(marca,modelo,anio,p,altura,arranque);
                    }else {
                        System.out.println("Ya esta asignado");
                    }
                }break;
                case 4:{
                    System.out.println("Ingrese la marca de vehiculos que quiere buscar: ");
                    marca=sc.nextLine();
                    List<Vehiculo> lista= u.buscarVehiciuloMarca(marca);
                    System.out.println(lista);
                }break;
                case 5:{
                    System.out.println(u.listarVehiculos());
                }break;
                case 6:{
                    System.out.println(u.listarPropietarios());
                }break;
                case 7:{
                    System.out.println(u.listarAutomiviles());
                }break;
                case 8: {
                    System.out.println("Ingrese la marca de la moto para buscar:");
                    marca =sc.nextLine();
                    System.out.println(u.listarNombreAnioArranqueMotoXMarca(marca));
                }break;
                case 9: {
                    System.out.println("Ingrese la cedula: ");
                    cedula= sc.nextLine();
                    System.out.println("ingrese la marca");
                    marca=sc.nextLine();
                    System.out.println("anio:");
                    anio=Integer.parseInt(sc.nextLine());

                    int valor=u.matricular(cedula,marca,anio);
                    if (valor!=-1){
                        System.out.println("valor\n"+valor+ "matricula");
                    }else{
                        System.out.println("Intentalo de nuevo y verifica los datos");

                    }
                }break;
                case 10:{
                    System.out.println("saliendo...");
                }break;
            }
        }while (opc != 10);
    }
}