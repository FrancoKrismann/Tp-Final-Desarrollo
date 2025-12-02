public class Ruta {
    private String numeroRuta;
    private String ciudadOrigen;
    private String ciudadDestino;
    private int distanciaKm;
    private boolean esInternacional;
    
    // Constructor
    public Ruta(String numeroRuta, String ciudadOrigen, String ciudadDestino, int distanciaKm, boolean esInternacional) {
        this.numeroRuta = numeroRuta;
        this.ciudadOrigen = ciudadOrigen;
        this.ciudadDestino = ciudadDestino;
        this.distanciaKm = distanciaKm;
        this.esInternacional = esInternacional;
    }
    
    //Observadores
    public String getNumeroRuta() {
        return numeroRuta;
    }
    
    public String getCiudadOrigen() {
        return ciudadOrigen;
    }
    
    public String getCiudadDestino() {
        return ciudadDestino;
    }
    
    public double getDistanciaKm() {
        return distanciaKm;
    }
    
    public boolean esInternacional() {
        return esInternacional;
    }
    
    public String toString() {
        return "Ruta{" +
                "numeroRuta=" + numeroRuta +
                ", ciudadOrigen='" + ciudadOrigen + '\'' +
                ", ciudadDestino='" + ciudadDestino + '\'' +
                ", distanciaKm=" + distanciaKm +
                ", esInternacional=" + esInternacional +
                '}';
    }

    public boolean equals(Ruta ruta){
        boolean igual;
        if (this.numeroRuta == ruta.numeroRuta) {
            igual = true;
        } else {
            igual = false;
        }
        return igual;
    }

    //Modificadores
    public void setNumeroRuta(String numeroRuta) {
        this.numeroRuta = numeroRuta;
    }
    
    public void setCiudadOrigen(String ciudadOrigen) {
        this.ciudadOrigen = ciudadOrigen;
    }
    
    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }
    
    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }
    
    public void setEsInternacional(boolean esInternacional) {
        this.esInternacional = esInternacional;
    }
}

