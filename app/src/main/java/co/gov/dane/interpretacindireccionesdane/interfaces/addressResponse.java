package co.gov.dane.interpretacindireccionesdane.interfaces;

import androidx.annotation.NonNull;

public class addressResponse {
    private String direccion_original;
    private String direccion_salida;
    private String via_principal;
    private String via;
    private String letra_via;
    private String prefijo_bis;
    private String letra_bis;
    private String via_generadora;
    private String letra_via_generadora;
    private String prefijo_bis_generadora;
    private String letra_bis_generadora;
    private String numero_placa;
    private String cuadrante;
    private String complemento;

    public String getDireccion_original() {
        return direccion_original;
    }

    public void setDireccion_original(String direccion_original) {
        this.direccion_original = direccion_original;
    }

    public String getDireccion_salida() {
        return direccion_salida;
    }

    public void setDireccion_salida(String direccion_salida) {
        this.direccion_salida = direccion_salida;
    }

    public String getVia_principal() {
        return via_principal;
    }

    public void setVia_principal(String via_principal) {
        this.via_principal = via_principal;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getLetra_via() {
        return letra_via;
    }

    public void setLetra_via(String letra_via) {
        this.letra_via = letra_via;
    }

    public String getPrefijo_bis() {
        return prefijo_bis;
    }

    public void setPrefijo_bis(String prefijo_bis) {
        this.prefijo_bis = prefijo_bis;
    }

    public String getLetra_bis() {
        return letra_bis;
    }

    public void setLetra_bis(String letra_bis) {
        this.letra_bis = letra_bis;
    }

    public String getVia_generadora() {
        return via_generadora;
    }

    public void setVia_generadora(String via_generadora) {
        this.via_generadora = via_generadora;
    }

    public String getLetra_via_generadora() {
        return letra_via_generadora;
    }

    public void setLetra_via_generadora(String letra_via_generadora) {
        this.letra_via_generadora = letra_via_generadora;
    }

    public String getPrefijo_bis_generadora() {
        return prefijo_bis_generadora;
    }

    public void setPrefijo_bis_generadora(String prefijo_bis_generadora) {
        this.prefijo_bis_generadora = prefijo_bis_generadora;
    }

    public String getLetra_bis_generadora() {
        return letra_bis_generadora;
    }

    public void setLetra_bis_generadora(String letra_bis_generadora) {
        this.letra_bis_generadora = letra_bis_generadora;
    }

    public String getNumero_placa() {
        return numero_placa;
    }

    public void setNumero_placa(String numero_placa) {
        this.numero_placa = numero_placa;
    }

    public String getCuadrante() {
        return cuadrante;
    }

    public void setCuadrante(String cuadrante) {
        this.cuadrante = cuadrante;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    @NonNull
    public String toString() {
        return "Direccion Original: " + (direccion_original != null ? direccion_original : "") + "\n" +
                "Direccion Normalizada: " + (direccion_salida != null ? direccion_salida : "") + "\n" +
                "Direccion Complemento: " + ("" != null ? "" : "") + "\n" +
                "Tipo: " + ("domiciliaria") + "\n" +
                "Tipo Via: " + (via_principal != null ? via_principal : "") + "\n" +
                "Numero Via: " + (via != null ? via : "") + "\n" +
                "Letra N Via: " + (letra_via != null ? letra_via : "") + "\n" +
                "Tipo Via BIS: " + (prefijo_bis != null ? prefijo_bis : "") + "\n" +
                "Letra TV BIS: " + (letra_bis != null ? letra_bis : "") + "\n" +
                "Letra Cuadrante Via: " + (cuadrante != null ? cuadrante : "") + "\n" +
                "Letra Cuadrante Via G: " + (cuadrante != null ? cuadrante : "") + "\n" +
                "Numero Via G: " + (via_generadora != null ? via_generadora : "") + "\n" +
                "Letra N Via G: " + (letra_via_generadora != null ? letra_via_generadora : "") + "\n" +
                "Generadora BIS G: " + (prefijo_bis_generadora != null ? prefijo_bis_generadora : "") + "\n" +
                "Letra TV BIS G: " + (letra_bis_generadora != null ? letra_bis_generadora : "") + "\n" +
                "Numero Placa: " + (numero_placa != null ? numero_placa : "") + "\n" +
                "Letra Cuadrante Placa: " + (cuadrante != null ? cuadrante : "") + "\n" +
                "Complemento: " + (complemento != null ? complemento : "") + "\n" +
                "Posicion: " + "0";
    }
}
