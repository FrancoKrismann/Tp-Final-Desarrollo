public class Vuelos {
    private String codigoVuelo;
    private String identificacionAvion;
    private String nroRuta;
    private String dia;
    private String hora;
    private boolean realizado;
    
    // Constructor
    public Vuelos(String codigoVuelo, String identificacionAvion, String nroRuta, String dia, String hora) {
        this.codigoVuelo = codigoVuelo;
        this.identificacionAvion = identificacionAvion;
        this.nroRuta = nroRuta;
        this.dia = dia;
        this.hora = hora;
    }
    
    // Getters
    public String getCodigoVuelo() {
        return codigoVuelo;
    }
    
    public String getIdentificacionAvion() {
        return identificacionAvion;
    }
    
    public String getNroRuta() {
        return nroRuta;
    }
    
    public String getDia() {
        return dia;
    }
    
    public String getHora() {
        return hora;
    }

    public boolean isRealizado() {
        return realizado;
    }
    
    // Setters
    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }
    
    public void setIdentificacionAvion(String identificacionAvion) {
        this.identificacionAvion = identificacionAvion;
    }
    
    public void setNroRuta(String nroRuta) {
        this.nroRuta = nroRuta;
    }
    
    public void setDia(String dia) {
        this.dia = dia;
    }
    
    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setRealizado(boolean realizado) {   
        this.realizado = realizado;
    }
    
    public String toString() {
        return "Vuelos{" +
                "codigoVuelo='" + codigoVuelo + '\'' +
                ", identificacionAvion='" + identificacionAvion + '\'' +
                ", nroRuta=" + nroRuta +
                ", dia=" + dia +
                ", hora=" + hora +
                ", realizado=" + realizado +
                '}';
    }

    public boolean equals(Vuelos vuelo){
        boolean igual = false;
        if (this.codigoVuelo.equals(vuelo.codigoVuelo)) {
            igual = true;
        }else{
            igual = false;
        }
        return igual;
    }
}
