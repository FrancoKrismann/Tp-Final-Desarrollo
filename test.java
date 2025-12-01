import java.util.Scanner;
import java.util.regex.Pattern;

public class test{
    public static void main(String[] args) {
        Vuelos vuelos [][] = new Vuelos [7][14];
        Aviones aviones [] = new Aviones [50];
        Ruta rutas [] = new Ruta [50];        
    }

    //Patrones de validacion de identificadores
    private static final Pattern PATRON_ID_AVION = Pattern.compile(
        "^(LV-[A-Z]{3}|LQ-[A-Z]{3}|LV-X[0-9]{3}|LV-S[0-9]{3}|LV-SX[0-9]{3})$"
    );

    //Modulo de validacion de identificadores
    public static boolean idAvionValido(String id){
        boolean esValido;
        if (id == null){
            esValido = false;
        }else{
            esValido = PATRON_ID_AVION.matcher(id.trim().toUpperCase()).matches();
        }
        return esValido;
    }

    //Punto 2 (Agregar Avion)
    public static void cargarAvion(Aviones [] aviones) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese identificacion del avion: ");
        String id = sc.nextLine();
        if (idAvionValido(id) == false) {
            System.out.println("Identificacion invalida.");
            return;
        }
        System.out.println("Ingrese modelo del avion: ");
        String modelo = sc.nextLine();
        System.out.println("Ingrese cantidad de asientos del avion: ");
        int asientos = sc.nextInt();    
        Aviones nuevoAvion = new Aviones(id, modelo, asientos);
        for (int i = 0; i < aviones.length; i++) {
            if (nuevoAvion.equals(aviones[i])) {
                System.out.println("El avion ya se encuentra cargado.");
                return;
            } else if (aviones[i] == null) {
                aviones[i] = nuevoAvion;
                System.out.println("Avion cargado exitosamente.");
                return;
            }
        }

    }
    
    //Patron de validacion de numero de ruta
    private static final Pattern PATRON_NRO_RUTA = Pattern.compile(
        "^AR-[0-9]{3}$"
    );

    //Modulo de validacion de numero de ruta
    public static boolean nroRutaValido(String nroRuta){
        boolean esValido;
        if (nroRuta == null){
            esValido = false;
        }else{
            esValido = PATRON_NRO_RUTA.matcher(nroRuta.trim().toUpperCase()).matches();
        }
        return esValido;
    }

    //Modulo de validacion de dia de la semana
    public static boolean diaValido(String dia){
        String diasSemana [] = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        boolean esValido = false;
        int i = 0;
        while (esValido == false && i < diasSemana.length){ 
            if (dia.equalsIgnoreCase(diasSemana[i])) {
                esValido = true;
            }
            i++;
        }
        return esValido;
    }

    //Punto 3 (Agregar Vuelo)
    public static void agregarVuelo(Vuelos vuelos [][]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el numero de vuelo: ");
        String nroVuelo = sc.nextLine();

        System.out.println("Ingrese el avion asignado al vuelo: ");
        String idAvion = sc.nextLine();
        if (idAvionValido(idAvion) == false) {
            System.out.println("Identificacion invalida.");
            return;
        }

        System.out.println("Ingrese la ruta del vuelo: ");
        String nroRuta = sc.nextLine();
        if(nroRutaValido(nroRuta) == false){
            System.out.println("Numero de ruta invalido.");
            return;
        }

        System.out.println("Ingrese el dia del vuelo: ");
        String dia = sc.nextLine();
        if (diaValido(dia) == false) {
            System.out.println("Dia invalido.");
            return;
        }

        System.out.println("Ingrese la hora del vuelo (8 hs - 22 hs): ");
        String hora = sc.nextLine();

        Vuelos nuevoVuelo = new Vuelos(nroVuelo, idAvion, nroRuta, dia, hora);

        int i = 0;
        int j = 0;
        while (vuelos[i][j] != null) {
            if(nuevoVuelo.equals(vuelos[i][j]) == true) {
                System.out.println("El vuelo ya se encuentra cargado.");
                return;           
            }else 
                if (vuelos[i][j] == null) {
                    vuelos[i][j] = nuevoVuelo;
                    System.out.println("Vuelo cargado exitosamente.");
                    return;
                }else{
                    j++;
                    if (j == 14) {
                        j = 0;
                        i++;
                }
            }
        }

    }

    //Modulo de busqueda de Avion en la lista por identificacion
    public static Aviones buscarAvionesPorIdentificacion(Aviones [] aviones, String idAvion) {
        Aviones avionBuscado = null;
        for (int i = 0; i < aviones.length; i++) {
            if (aviones[i] != null && aviones[i].getIdentificacion().equals(idAvion)) {
                avionBuscado = aviones[i];
            }
        }
        return avionBuscado;
    }

    //Modulo de busqueda de Ruta en la lista por numero de ruta
    public static Ruta buscarRutaPorNro(Ruta [] rutas, String nroRuta) {
        Ruta rutaBuscada = null;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null && rutas[i].getNumeroRuta().equals(nroRuta)) {
                rutaBuscada = rutas[i];
            }
        }
        return rutaBuscada;
    }

    //Punto 4 (Registrar vuelo realizado)
    public static void vueloRealizado(Vuelos vuelos [][], Aviones aviones [], Ruta rutas []) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero de vuelo realizado: ");
        String nroVuelo = sc.nextLine();
        boolean vueloEncontrado = false;
        for (int i = 0; i < vuelos.length; i++) {
            for (int j = 0; j < vuelos[i].length; j++) {
                if (vuelos[i][j] != null && vuelos[i][j].getCodigoVuelo().equals(nroVuelo)) {
                    vueloEncontrado = true;
                    if (vuelos[i][j].isRealizado() == true) {
                        System.out.println("El vuelo ya fue registrado como realizado.");
                        return;
                    } else {
                        vuelos[i][j].setRealizado(true);
                        Aviones avion = buscarAvionesPorIdentificacion(aviones, vuelos[i][j].getIdentificacionAvion());
                        Ruta ruta = buscarRutaPorNro(rutas, vuelos[i][j].getNroRuta());
                        if (avion != null && ruta != null) {
                            avion.setCantidadVuelos(avion.getCantidadVuelos() + 1);
                            avion.setKmRecorridos(avion.getKmRecorridos() + (int) ruta.getDistanciaKm());
                            System.out.println("Vuelo registrado como realizado exitosamente.");
                            return;
                        } else {
                            System.out.println("Error al actualizar los datos del avion o la ruta.");
                            return;
                        }
                    }
                }
            }
        }
        if (!vueloEncontrado) {
            System.out.println("El vuelo no se encuentra registrado.");
        }
    }

    //Punto 5 (Promedio semanal de pasajeros)
    public static int pasajerosSemanales(Vuelos vuelos [][], Aviones aviones [], int i, int j){
        int sumaPasajeros = 0;
        int promedio = 0;
        if (i  == vuelos.length){
            return promedio = sumaPasajeros / 7;
        }

        if (i < vuelos.length){
            if (j < vuelos[i].length){
                if(vuelos[i][j] != null){
                    Aviones avion = buscarAvionesPorIdentificacion(aviones, null);
                    int pasajeros = avion.getCantidadAsientos();
                    sumaPasajeros = pasajeros + pasajerosSemanales(vuelos, aviones, i, j + 1);
                }
            }else{
                if (j == vuelos[i].length){
                    sumaPasajeros =  pasajerosSemanales(vuelos, aviones, i + 1, 0);
                }
            }
        }
        
        return promedio;
    }

}