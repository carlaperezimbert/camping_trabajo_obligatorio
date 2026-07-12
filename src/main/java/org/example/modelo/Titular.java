package org.example.modelo;

public class Titular {

    private String nombreCompleto;
    private String numeroDocumento;
    private String numeroTelefono;
    private boolean esUruguayo;
    private String numeroTarjetaCredito;

    public Titular(String nombreCompleto, String numeroDocumento, String numeroTelefono, boolean esUruguayo, String numeroTarjetaCredito) {
        this.nombreCompleto = nombreCompleto;
        this.numeroDocumento = numeroDocumento;
        this.numeroTelefono = numeroTelefono;
        this.esUruguayo = esUruguayo;
        this.numeroTarjetaCredito = numeroTarjetaCredito;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public boolean isEsUruguayo() {
        return esUruguayo;
    }

    public String getNumeroTarjetaCredito() {
        return numeroTarjetaCredito;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public void setEsUruguayo(boolean esUruguayo) {
        this.esUruguayo = esUruguayo;
    }

    public void setNumeroTarjetaCredito(String numeroTarjetaCredito) {
        this.numeroTarjetaCredito = numeroTarjetaCredito;
    }
}
