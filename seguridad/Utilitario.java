package seguridad;

import java.util.ArrayList;
import java.util.List;

public class Utilitario {
    private List<Empleado> listaEmpleados;

    public Utilitario() {
        listaEmpleados = new ArrayList<>();
    }

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void agregarEmpleado(String cedula, String nombre) {
        int indice = buscarEmpleado(cedula);
        if (indice == -1) {
            listaEmpleados.add(new Empleado(cedula, nombre));
        } else {
            System.out.printf("Empleado con la cedula %s ya existe\n", cedula);
        }
    }

    public int buscarEmpleado(String cedula) {
        for (int i = 0; i < listaEmpleados.size(); i++) {
            if (listaEmpleados.get(i).getCedula().equals(cedula)) {
                return i;
            }
        }
        return -1;
    }

    public void agregarAutenticacionHuella(String cedula, String huella, int lvlsSeguridad) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1) {
            listaEmpleados.get(indice).adicionarAutenticacion(new HuellaDigital(lvlsSeguridad, huella));
        }
    }

    public void agregarAutenticacionToken(String cedula, String token, int lvlsSeguridad) {
        int indice = buscarEmpleado(cedula);
        if (indice != -1) {
            listaEmpleados.get(indice).adicionarAutenticacion(new TokenSeguridad(lvlsSeguridad, token));
        }
    }
}
