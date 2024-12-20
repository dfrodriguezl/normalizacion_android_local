package co.gov.dane.interpretacindireccionesdane.normalizador;

public class Direccion {

    private String direccionOriginal;
    private String direccionNormalizada;
    private String direccionComplemento;
    private String tipo;
    private String tipoVia;
    private String numeroVia;
    private String letraNVia;
    private String tipoViaBIS;
    private String letraTVBIS;
    private String letraCuadranteVia;
    private String letraCuadranteViaG;
    private String numeroViaG;
    private String letraNViaG;
    private String generadoraBISG;
    private String letraTVBISG;
    private String numeroPlaca;
    private String letraCuadrantePlaca;
    private String complemento;
    private int posicion=0;

    // Constructor por defecto
    public Direccion() {
    }

    // Getters y Setters

    public String getDireccionOriginal() {
        return direccionOriginal;
    }

    public void setDireccionOriginal(String direccionOriginal) {
        this.direccionOriginal = direccionOriginal;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipoVia() {
        return tipoVia;
    }

    public void setTipoVia(String tipoVia) {
        this.tipoVia = tipoVia;
    }

    public String getNumeroVia() {
        return numeroVia;
    }

    public void setNumeroVia(String numeroVia) {
        this.numeroVia = numeroVia;
    }

    public String getLetraNVia() {
        return letraNVia;
    }

    public void setLetraNVia(String letraNVia) {
        this.letraNVia = letraNVia;
    }

    public String getTipoViaBIS() {
        return tipoViaBIS;
    }

    public void setTipoViaBIS(String tipoViaBIS) {
        this.tipoViaBIS = tipoViaBIS;
    }

    public String getLetraTVBIS() {
        return letraTVBIS;
    }

    public void setLetraTVBIS(String letraTVBIS) {
        this.letraTVBIS = letraTVBIS;
    }

    public String getLetraCuadranteVia() {
        return letraCuadranteVia;
    }

    public void setLetraCuadranteVia(String letraCuadranteVia) {
        this.letraCuadranteVia = letraCuadranteVia;
    }

    public String getNumeroViaG() {
        return numeroViaG;
    }

    public void setNumeroViaG(String numeroViaG) {
        this.numeroViaG = numeroViaG;
    }

    public String getLetraNViaG() {
        return letraNViaG;
    }

    public void setLetraNViaG(String letraNViaG) {
        this.letraNViaG = letraNViaG;
    }

    public String getGeneradoraBISG() {
        return generadoraBISG;
    }

    public void setGeneradoraBISG(String generadoraBISG) {
        this.generadoraBISG = generadoraBISG;
    }

    public String getLetraTVBISG() {
        return letraTVBISG;
    }

    public void setLetraTVBISG(String letraTVBISG) {
        this.letraTVBISG = letraTVBISG;
    }

    public String getNumeroPlaca() {
        return numeroPlaca;
    }

    public void setNumeroPlaca(String numeroPlaca) {
        this.numeroPlaca = numeroPlaca;
    }

    public String getLetraCuadrantePlaca() {
        return letraCuadrantePlaca;
    }

    public void setLetraCuadrantePlaca(String letraCuadrantePlaca) {
        this.letraCuadrantePlaca = letraCuadrantePlaca;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getDireccionNormalizada() {
        return direccionNormalizada;
    }

    public void setDireccionNormalizada(String direccionNormalizada) {
        this.direccionNormalizada = direccionNormalizada;
    }


    public String getDireccionComplemento() {
        return direccionComplemento;
    }

    public void setDireccionComplemento(String direccionComplemento) {
        this.direccionComplemento = direccionComplemento;
    }

    /**
     * @return the letraCuadranteViaG
     */
    public String getLetraCuadranteViaG() {
        return letraCuadranteViaG;
    }

    /**
     * @param letraCuadranteViaG the letraCuadranteViaG to set
     */
    public void setLetraCuadranteViaG(String letraCuadranteViaG) {
        this.letraCuadranteViaG = letraCuadranteViaG;
    }

    /**
     * @return the posicion
     */
    public int getPosicion() {
        return posicion;
    }

    /**
     * @param posicion the posicion to set
     */
    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }
    
    @Override
    public String toString() {
        return "{"
                + "\"direccionOriginal\":\"" + (direccionOriginal != null ? direccionOriginal : "") + "\","
                + "\"direccionNormalizada\":\"" + (direccionNormalizada != null ? direccionNormalizada : "") + "\","
                + "\"direccionComplemento\":\"" + (direccionComplemento != null ? direccionComplemento : "") + "\","
                + "\"tipo\":\"" + (tipo != null ? tipo : "") + "\","
                + "\"tipoVia\":\"" + (tipoVia != null ? tipoVia : "") + "\","
                + "\"numeroVia\":\"" + (numeroVia != null ? numeroVia : "") + "\","
                + "\"letraNVia\":\"" + (letraNVia != null ? letraNVia : "") + "\","
                + "\"tipoViaBIS\":\"" + (tipoViaBIS != null ? tipoViaBIS : "") + "\","
                + "\"letraTVBIS\":\"" + (letraTVBIS != null ? letraTVBIS : "") + "\","
                + "\"letraCuadranteVia\":\"" + (letraCuadranteVia != null ? letraCuadranteVia : "") + "\","
                + "\"letraCuadranteViaG\":\"" + (letraCuadranteViaG != null ? letraCuadranteViaG : "") + "\","
                + "\"numeroViaG\":\"" + (numeroViaG != null ? numeroViaG : "") + "\","
                + "\"letraNViaG\":\"" + (letraNViaG != null ? letraNViaG : "") + "\","
                + "\"generadoraBISG\":\"" + (generadoraBISG != null ? generadoraBISG : "") + "\","
                + "\"letraTVBISG\":\"" + (letraTVBISG != null ? letraTVBISG : "") + "\","
                + "\"numeroPlaca\":\"" + (numeroPlaca != null ? numeroPlaca : "") + "\","
                + "\"letraCuadrantePlaca\":\"" + (letraCuadrantePlaca != null ? letraCuadrantePlaca : "") + "\","
                + "\"complemento\":\"" + (complemento != null ? complemento : "") + "\","
                + "\"posicion\":" + posicion
                + "}";
    }


    public String resultado() {
        return "Direccion Original: " + (direccionOriginal != null ? direccionOriginal : "") + "\n" +
                "Direccion Normalizada: " + (direccionNormalizada != null ? direccionNormalizada : "") + "\n" +
                "Direccion Complemento: " + (direccionComplemento != null ? direccionComplemento : "") + "\n" +
                "Tipo: " + (tipo != null ? tipo : "") + "\n" +
                "Tipo Via: " + (tipoVia != null ? tipoVia : "") + "\n" +
                "Numero Via: " + (numeroVia != null ? numeroVia : "") + "\n" +
                "Letra N Via: " + (letraNVia != null ? letraNVia : "") + "\n" +
                "Tipo Via BIS: " + (tipoViaBIS != null ? tipoViaBIS : "") + "\n" +
                "Letra TV BIS: " + (letraTVBIS != null ? letraTVBIS : "") + "\n" +
                "Letra Cuadrante Via: " + (letraCuadranteVia != null ? letraCuadranteVia : "") + "\n" +
                "Letra Cuadrante Via G: " + (letraCuadranteViaG != null ? letraCuadranteViaG : "") + "\n" +
                "Numero Via G: " + (numeroViaG != null ? numeroViaG : "") + "\n" +
                "Letra N Via G: " + (letraNViaG != null ? letraNViaG : "") + "\n" +
                "Generadora BIS G: " + (generadoraBISG != null ? generadoraBISG : "") + "\n" +
                "Letra TV BIS G: " + (letraTVBISG != null ? letraTVBISG : "") + "\n" +
                "Numero Placa: " + (numeroPlaca != null ? numeroPlaca : "") + "\n" +
                "Letra Cuadrante Placa: " + (letraCuadrantePlaca != null ? letraCuadrantePlaca : "") + "\n" +
                "Complemento: " + (complemento != null ? complemento : "") + "\n" +
                "Posicion: " + posicion;
    }


}
