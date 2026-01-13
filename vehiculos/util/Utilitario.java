package vehiculos.util;

import vehiculos.util.negocio.Auto;
import vehiculos.util.negocio.Moto;
import vehiculos.util.negocio.Propietario;
import vehiculos.util.negocio.Vehiculo;

import java.util.ArrayList;
import java.util.List;


public class Utilitario {
    private List<Propietario> propietarios;
    private List<Vehiculo> vehiculos;

    //NO tiene constructor por parametros, es por defecto (inicializa las listas
    public Utilitario() {
        propietarios = new ArrayList<>();
        vehiculos = new ArrayList<>();
    }

    //Requerimientos aca - Metodos para guardar datos
    public void agregarPropietario(String cedula, String nombre, String telefono) {
        Propietario pr = buscarPropietario(cedula);
        if (pr == null) {
            propietarios.add(new Propietario(cedula, nombre, telefono));
        } else {
            System.out.println("Propietario ya existe");
        }
        // Quitada la línea duplicada: propietarios.add(...) fuera del if
    }


    public Propietario buscarPropietario(String cedula) {
        for (Propietario p : propietarios) {
            if (p.getCedula().equals(cedula)) {
                return p;
            }
        }
        return null;
    }

    public List<Vehiculo> buscarVehiciuloMarca(String marca) {
        List<Vehiculo> buscar = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca)) {
                buscar.add(v);
            }
        }
        return buscar;
    }

    public String listarVehiculos() {
        String aux = " ";
        for (int i = 0; i < vehiculos.size(); i++) {
            aux += vehiculos.get(i);
            aux += "\n";
        }
        return aux;
    }

    public String listarNombreAnioArranqueMotoXMarca(String marca) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < vehiculos.size(); i++) {
            if (vehiculos.get(i).getMarca().equalsIgnoreCase(marca)) {
                if (vehiculos.get(i) instanceof Moto) {
                    Moto m = (Moto) vehiculos.get(i);
                    sb.append("Nombre: ").append(m.getDuenio().getNombre());
                    sb.append("\nAño: ").append(m.getAnio());
                    sb.append("\nArranque: ").append(m.getArranque());
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    public String listarAutomiviles() {
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v : vehiculos) {
            if (v instanceof Auto) {
                Auto a = (Auto) v;
                sb.append(a);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String listarPropietarios() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < propietarios.size(); i++) {
            sb.append(propietarios.get(i).toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public int matricular(String cedula, String marca, int anio) {
        for (Vehiculo v : vehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca) && v.getDuenio().getCedula().equals(cedula) && v.getAnio() == anio) {
                return v.matricula();
            }
        }
        return -1;
    }

    public void menu() {
        System.out.println("1. Agregar propietario");
        System.out.println("2. Asignar propietario a auto");
        System.out.println("3. Asignar propietario a moto");
        System.out.println("4. Buscar vehiculos por marca");
        System.out.println("5. Listar Vehiculos");
        System.out.println("6. Listar Propietarios");
        System.out.println("7. listar automiviles");
        System.out.println("8. mostrar motos segun marca");
        System.out.println("9. matricular");
        System.out.println("10. salir");
    }

    public void agregarAuto(String marca, String modelo, int anio, Propietario duenio, String traccion, String tipo) {
        vehiculos.add(new Auto(marca, modelo, anio, duenio, traccion, tipo));
    }

    public void agregarMoto(String marca, String modelo, int anio, Propietario duenio, double altura, String arranque) {
        vehiculos.add(new Moto(marca, modelo, anio, duenio, altura, arranque));
    }
}