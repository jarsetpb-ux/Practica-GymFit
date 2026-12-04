package modelo;

public class Socio {
    private String documentoSocio;
    private String nombreSocio;
    private String plan;

    public Socio(String documentoSocio, String nombreSocio, String plan) {
        this.documentoSocio = documentoSocio;
        this.nombreSocio = nombreSocio;
        this.plan = plan;
    }

    public String getDocumentoSocio() {
        return documentoSocio;
    }

    public String getNombreSocio() {
        return nombreSocio;
    }

    public String getPlan() {
        return plan;
    }
    
    
    
}
