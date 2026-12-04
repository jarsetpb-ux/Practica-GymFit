package modelo;

import java.util.ArrayList;

public class ClaseGrupal {
    private String codigoClase;
    private String nombreClase;
    private int cupo;
    
    ArrayList<Socio> inscritos;
    ArrayList<Socio> listaEspera;

    public ClaseGrupal(String codigoClase, String nombreClase, int cupo) {
        this.codigoClase = codigoClase;
        this.nombreClase = nombreClase;
        this.cupo = cupo;
        
        inscritos = new ArrayList<>();
        listaEspera = new ArrayList<>();
    }

    public String getCodigoClase() {
        return codigoClase;
    }

    public String getNombreClase() {
        return nombreClase;
    }

    public int getCupo() {
        return cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public ArrayList<Socio> getListaEspera() {
        return listaEspera;
    }
    
}
