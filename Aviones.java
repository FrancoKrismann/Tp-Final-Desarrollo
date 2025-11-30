public class Aviones {
    private String identificacion;
    private String modelo;
    private int cantidadVuelos;
    private int cantidadAsientos;
    private int kmRecorridos;

    public Aviones(String identificacion, String modelo, int cantidadAsientos) {
        this.identificacion = identificacion;
        this.modelo = modelo;
        this.cantidadAsientos = cantidadAsientos;
        this.cantidadVuelos = 0;
        this.kmRecorridos = 0;
    }

    public Aviones (String identificacion, String modelo, int cantidadVuelos, int cantidadAsientos, int kmRecorridos) {
        this.identificacion = identificacion;
        this.modelo = modelo;
        this.cantidadVuelos = cantidadVuelos;
        this.cantidadAsientos = cantidadAsientos;
        this.kmRecorridos = kmRecorridos;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCantidadVuelos() {
        return cantidadVuelos;
    }

    public int getCantidadAsientos() {
        return cantidadAsientos;
    }

    public int getKmRecorridos() {
        return kmRecorridos;
    }

    public String toString() {
        return "Avion{" +
                "identificacion='" + identificacion + '\'' +
                ", modelo='" + modelo + '\'' +
                ", cantidadVuelos=" + cantidadVuelos +
                ", cantidadAsientos=" + cantidadAsientos +
                ", kmRecorridos=" + kmRecorridos +
                '}';
    }

    public boolean equals(Aviones avion){
        boolean igual = false;
        if (this.identificacion.equals(avion.identificacion)) {
            igual = true;
            
        }else{
            igual = false;
        }
        return igual;
    }

    public void setCantidadVuelos(int cantidadVuelos) {
        this.cantidadVuelos = cantidadVuelos;
    }

    public void setKmRecorridos(int kmRecorridos) {
        this.kmRecorridos = kmRecorridos;
    }

}