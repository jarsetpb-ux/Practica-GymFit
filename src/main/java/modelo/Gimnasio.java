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
    
    private Socio buscarSocio(String documento) {
        for (Socio s : socios) {
            if (s.getDocumentoSocio().equals(documento)) {
                return s;
            }
        }
        return null;
    }
    
    private int contarCLasesInscritas(String documento){
        int cantidad = 0;
        for(ClaseGrupal c: clases){
            for(Socio s: c.getInscritos()){
                if(s.getDocumentoSocio().equals(documento)){
                    cantidad++;
                }
            }
        }
        return cantidad;
    }
    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {
        codigo = codigo.trim();
        nombre = nombre.trim();
                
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
        hoja += claseActual.getCodigoClase()+ " - " + claseActual.getNombreClase()
              + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ")\n";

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

        hoja += "\n";
    }

    return hoja; 
}
    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        documento = documento.trim();
        nombre = nombre.trim();
        plan = plan.trim();
        codigoClase = codigoClase.trim();

        if(clases == null){
            return "Error: no hay clases registradas";
        }
        
        if(documento.isEmpty() || nombre.isEmpty()){
            return "Error: el nombre y el documento son obligatorios";
        }
        
        ClaseGrupal clase = buscarCodigo(codigoClase);
        Socio socio = buscarSocio(documento);
        
        if(socio != null){
            if(!socio.getNombreSocio().equalsIgnoreCase(nombre)){
                return "Error: el documento "+documento+" es de "
                        +socio.getNombreSocio();
            }
        }
        else{
            socio = new Socio(documento,nombre,plan);
            socios.add(socio);
        }
        for(Socio s: clase.getInscritos()){
            if(s.getDocumentoSocio().equals(documento)){
                return "ERROR: ya esta inscrito en " + codigoClase;
            }
        }
        for(Socio s: clase.getListaEspera()){
            if(s.getDocumentoSocio().equals(documento)){
                return "ERROR: ya esta en espera en " + codigoClase;
            }
        }
        
        int cantidad = contarCLasesInscritas(documento);
        
        if(socio.getPlan().equals("BASICO") && cantidad>=2){
            return "Error: plan BASICO con 2 clases";
        }
        
        if(clase.getInscritos().size() < clase.getCupo()){
            clase.getInscritos().add(socio);
            
            String mensaje = "Inscrito "+clase.getInscritos().size()
                    +"/"+clase.getCupo();
            
            int totalClases = contarCLasesInscritas(documento);
            
            if(socio.getPlan().equals("BASICO") && totalClases == 2){
                mensaje += "\n "+socio.getNombreSocio()+" ya tiene 2 clases";
            }
            return mensaje;
        }
        else{
            clase.getListaEspera().add(socio);
            return "Clase llena: espera en posicion"
                    +clase.getListaEspera().size();
        }
    }
    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        documento = documento.trim();
        codigoClase = codigoClase.trim();
        
        ClaseGrupal clase = buscarCodigo(codigoClase);
        
        if(clase == null){
            return "Error: "+ codigoClase +" no existe";
        }
        
        Socio socio = buscarSocio(documento);
        
        if(socio == null){
            return "Error: "+ documento+ " no existe";
        }
        
        for( int i = 0; i < clase.getListaEspera().size(); i++){
            if(clase.getListaEspera().get(i).getDocumentoSocio().equals(documento)){
                clase.getListaEspera().remove(i);
                return socio.getNombreSocio()+" sale de "
                        +"la lista de espera de "+codigoClase;
            }
        }
        
        boolean encontrado = false;
        for (int i = 0; i < clase.getInscritos().size(); i++) {
            if (clase.getInscritos().get(i).getDocumentoSocio().equals(documento)) {

                clase.getInscritos().remove(i);
                encontrado = true;
                break;
            }
        }
        
        if(!encontrado){
            return "Error: " + socio.getNombreSocio()
                    + " no esta en " + codigoClase;
        }
        String resultado = socio.getNombreSocio()+ " sale de " + codigoClase;

        boolean promovido = false;

        for (int i = 0; i < clase.getListaEspera().size(); i++) {

            Socio siguiente = clase.getListaEspera().get(i);

            int cantidad = contarCLasesInscritas(siguiente.getDocumentoSocio());

            if (siguiente.getPlan().equals("BASICO") && cantidad >= 2) {

                resultado += ". " + siguiente.getNombreSocio()
                        + " se salta (" + cantidad + " clases)";

            } else {

                clase.getListaEspera().remove(i);
                clase.getInscritos().add(siguiente);

                resultado += ". " + siguiente.getNombreSocio()
                        + " pasa a inscrito (" + clase.getInscritos().size()
                        + "/" + clase.getCupo() + ")";

                promovido = true;
                break;
            }
        }

        if (!promovido) {
            resultado += ". Nadie pudo ocupar el cupo";
        }

        return resultado;
    }
    
}