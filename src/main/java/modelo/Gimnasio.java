package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {

    private ArrayList<Socio> socios;
    private ArrayList<ClaseGrupal> clases;

    public Gimnasio() {
        socios = new ArrayList<>();
        clases = new ArrayList<>();
    }
    
    private ClaseGrupal buscarCodigo(String codigo){
        for(ClaseGrupal cod: clases){
            if(cod.getCodigoClase().equalsIgnoreCase(codigo))
                return cod;
        }
        return null;
    }
    
    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {
        if(codigo.isEmpty() || nombre.isEmpty()){
            return "Error: Codigo y Nombre son obligatorios";
        }
        if(buscarCodigo(codigo) != null){
            return "Error: el Codigo ya existe";
        }
        if(cupo < 1 || cupo > 30){
            return "Error: el cupo debe ser entre 1 y 30";
        }
        ClaseGrupal nuevaClase = new ClaseGrupal(codigo, nombre, cupo);
        clases.add(nuevaClase);
        return "Clase " + codigo + " Registrada";
    }
    // RF1. Clases grupales - boton "Ver clases"
    public String verClases() {
    if (clases.isEmpty()) {
        return "No hay clases registradas";
    }

    String hoja = "";

    for (ClaseGrupal claseActual : clases) {
        // 1. Encabezado: codigo, nombre y (cuantos inscritos hay / cupo maximo)
        hoja += claseActual.getCodigoClase()+ " - " + claseActual.getNombreClase()
              + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ")\n";

        // 2. Recorrido pequeno para los inscritos de ESTA clase
        hoja += "  Inscritos: ";
        if (claseActual.getInscritos().isEmpty()) {
            hoja += "Ninguno";
        } else {
            for (Socio s : claseActual.getInscritos()) {
                hoja += s.getNombreSocio()+ ", ";
            }
        }
        hoja += "\n";
        
        hoja += " Lista Espera:";
        if(claseActual.getListaEspera().isEmpty()) {
            hoja += "Ninguno";
        } else {
            for (Socio p: claseActual.getListaEspera()) {
                
            }
        }

        hoja += "\n"; // Espacio en blanco para separar la siguiente clase
    }

    return hoja; // SIEMPRE afuera del for
}
    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        return "inscribir: sin implementar";
    }
    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        return "cancelar: sin implementar";
    }
}