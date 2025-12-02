import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SistemaAerolinea {

    private static final int MAX_AVIONES = 50;
    private static final int MAX_RUTAS   = 50;
    private static final int MAX_VUELOS  = 200;

    private static final int HORA_MINIMA = 8;   
    private static final int HORA_MAXIMA = 22;  
    private static final int CANT_DIAS   = 7;   
    private static final int CANT_HORAS  = (HORA_MAXIMA - HORA_MINIMA) + 1; // 15

    private Aviones[] aviones;
    private Ruta[] rutas;
    private Vuelos[] vuelos;

    private int cantAviones;
    private int cantRutas;
    private int cantVuelos;

    private Vuelos[][] cronograma;

    public SistemaAerolinea() {
        aviones = new Aviones[MAX_AVIONES];
        rutas   = new Ruta[MAX_RUTAS];
        vuelos  = new Vuelos[MAX_VUELOS];

        cantAviones = 0;
        cantRutas   = 0;
        cantVuelos  = 0;

        cronograma = new Vuelos[CANT_DIAS][CANT_HORAS];
    }

    public void cargarAviones(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {

            String linea;
            while ((linea = br.readLine()) != null && cantAviones < MAX_AVIONES) {
                linea = linea.trim();
                if (linea.isEmpty()) {
                    continue; // salta líneas vacías
                }

                String[] partes = linea.split(";");
                String identificacion   = partes[0];
                String modelo           = partes[1];
                int cantidadVuelos      = Integer.parseInt(partes[2]);
                int cantidadAsientos    = Integer.parseInt(partes[3]);
                int kmRecorridos        = Integer.parseInt(partes[4]);

                Aviones avion = new Aviones(identificacion, modelo, cantidadVuelos, cantidadAsientos, kmRecorridos);
                aviones[cantAviones] = avion;
                cantAviones++;
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo de aviones: " + e.getMessage());
        }
    }

    public void cargarRutas(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {

            String linea;
            while ((linea = br.readLine()) != null && cantRutas < MAX_RUTAS) {
                linea = linea.trim();
                if (linea.isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");
                String numeroRuta    = partes[0];
                String ciudadOrigen  = partes[1];
                String ciudadDestino = partes[2];
                int distanciaKm      = Integer.parseInt(partes[3]);
                boolean esInternacional = Boolean.parseBoolean(partes[4]);

                Ruta ruta = new Ruta(numeroRuta, ciudadOrigen, ciudadDestino, distanciaKm, esInternacional);
                rutas[cantRutas] = ruta;
                cantRutas++;
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo de rutas: " + e.getMessage());
        }
    }

    public void cargarVuelos(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {

            String linea;
            while ((linea = br.readLine()) != null && cantVuelos < MAX_VUELOS) {
                linea = linea.trim();
                if (linea.isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");
                String codigoVuelo       = partes[0];
                String identificacionAvion = partes[1];
                String nroRuta           = partes[2];
                String dia               = partes[3]; 
                String hora              = partes[4]; 
                boolean realizado        = Boolean.parseBoolean(partes[5]);

                Vuelos vuelo = new Vuelos(codigoVuelo, identificacionAvion, nroRuta, dia, hora);
                vuelo.setRealizado(realizado);
                vuelos[cantVuelos] = vuelo;
                cantVuelos++;

                int fila    = convertirDiaAIndice(dia);
                int columna = convertirHoraAIndice(hora);
                cronograma[fila][columna] = vuelo;
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo de vuelos: " + e.getMessage());
        }
    }

    private int convertirDiaAIndice(String dia) {
        dia = dia.toLowerCase();

        switch (dia) {
            case "lunes":     return 0;
            case "martes":    return 1;
            case "miercoles":
            case "miércoles": return 2;
            case "jueves":    return 3;
            case "viernes":   return 4;
            case "sabado":
            case "sábado":    return 5;
            case "domingo":   return 6;
            default:
                throw new IllegalArgumentException("Día inválido: " + dia);
        }
    }

    private int convertirHoraAIndice(String hora) {
        int h = Integer.parseInt(hora.substring(0, 2)); 
        int indice = h - HORA_MINIMA;
        if (indice < 0 || indice >= CANT_HORAS) {
            throw new IllegalArgumentException("Hora fuera de rango (08:00-22:00): " + hora);
        }
        return indice;
    }

    public Aviones[] getAviones() {
        return aviones;
    }

    public int getCantAviones() {
        return cantAviones;
    }

    public Ruta[] getRutas() {
        return rutas;
    }

    public int getCantRutas() {
        return cantRutas;
    }

    public Vuelos[] getVuelos() {
        return vuelos;
    }

    public int getCantVuelos() {
        return cantVuelos;
    }

    public Vuelos[][] getCronograma() {
        return cronograma;
    }
}
