import java.util.Scanner;
import java.util.regex.Pattern;

public class test{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaAerolinea sistema = new SistemaAerolinea();
        sistema.cargarAviones("Aviones.txt");
        sistema.cargarRutas("Rutas.txt");
        sistema.cargarVuelos("Vuelos.txt");
        int respuesta;
        do {
            System.out.println("¿Que operacion desea realizar?\n"+
                        "0. Salir\n"+
                        "1. Agregar Avion\n"+
                        "2. Agregar Vuelo\n"+
                        "3. Registrar Vuelo Realizado\n"+
                        "4. Promedio Semanal de Pasajeros\n"+
                        "5. Ordenar vuelos por la distancia\n"+
                        "6. Mostrar los datos de un Avion\n"+
                        "7. Vuelos de determinado rango de distancia\n"+
                        "8. Cantidad de vuelos sin horario asignado\n"+
                        "9. Vuelos internacionales por dia");
        respuesta = sc.nextInt();
        sc.nextLine(); 

        switch (respuesta) {
            case 0:
                System.out.println("Saliendo del programa.");
            break;
            case 1:
                cargarAvion(sistema.getAviones(), sc);
            break;
            case 2:
                agregarVuelo(sistema.getCronograma(), sc);
            break;
            case 3:
                vueloRealizado(sistema.getCronograma(), sistema.getAviones(), sistema.getRutas(), sc);
            break;
            case 4:
                int promedio = promedioSemanalDePasajeros(sistema.getCronograma(), sistema.getAviones());
                System.out.println("El promedio semanal de pasajeros es: "+promedio);
            break;
            case 5:
                ordenarVuelosPorDistancia(sistema.getCronograma(), sistema.getRutas(), sc);
            break;
            case 6:
                mostrarDatosAvion(sistema.getAviones(), sc);
            break;
            case 7:
                System.out.println("Ingrese la distancia menor: ");
                int distanciaMenor = sc.nextInt();
                System.out.println("Ingrese la distancia mayor: ");
                int distanciaMayor = sc.nextInt();
                Vuelos vuelosEnRango [] = vuelosDistancia(distanciaMenor, distanciaMayor, sistema.getCronograma(), sistema.getRutas());
                for (int i = 0; i < vuelosEnRango.length; i++) {
                    if (vuelosEnRango[i] != null) {
                        System.out.println(vuelosEnRango[i].toString());
                    }
                }
            break;
            case 8:
                int cantidadVuelosSinHorario = vueloSinHorario(sistema.getCronograma(), 0, 0);
                System.out.println("La cantidad de vuelos sin horario asignado es: "+cantidadVuelosSinHorario);
                
            break;
            case 9:
                vuelosInternacionalesPorDia(sistema.getCronograma(), sistema.getRutas());
            break;
            default:
                System.out.println("Opcion no valida.");
                break;
        }
        } while (respuesta != 0);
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
    public static void cargarAvion(Aviones [] aviones, Scanner sc) {
        System.out.println("Ingrese identificacion del avion: ");
        String id = sc.nextLine();
        if (idAvionValido(id) == false) {
            System.out.println("Identificacion invalida.");
        }else{
            System.out.println("Ingrese modelo del avion: ");
            String modelo = sc.nextLine();
            System.out.println("Ingrese cantidad de asientos del avion: ");
            int asientos = sc.nextInt();    
            Aviones nuevoAvion = new Aviones(id, modelo, asientos);
            for (int i = 0; i < aviones.length; i++) {
                if (nuevoAvion.equals(aviones[i]) == true) {
                        System.out.println("El avion ya se encuentra cargado.");
                }else{
                    if (aviones[i] == null) {
                        aviones[i] = nuevoAvion;
                        System.out.println("Avion cargado exitosamente.");
                        return;
                    }
                }
            }
        }
        

    }
    
    //Patron de validacion de numero de ruta
    private static final Pattern PATRON_NRO_RUTA = Pattern.compile(
        "^AR[0-9]{3}$"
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
    public static void agregarVuelo(Vuelos vuelos [][], Scanner sc) {
        System.out.println("Ingrese el numero de vuelo: ");
        String nroVuelo = sc.nextLine();

        System.out.println("Ingrese el avion asignado al vuelo: ");
        String idAvion = sc.nextLine();
        if (!idAvionValido(idAvion)) {
            System.out.println("Identificacion invalida.");
            return;
        }

        System.out.println("Ingrese la ruta del vuelo: ");
        String nroRuta = sc.nextLine();
        if (!nroRutaValido(nroRuta)) {
            System.out.println("Numero de ruta invalido.");
            return;
        }

        System.out.println("Ingrese el dia del vuelo: ");
        String dia = sc.nextLine();
        if (!diaValido(dia)) {
            System.out.println("Dia invalido.");
            return;
        }

        System.out.println("Ingrese la hora del vuelo (8 hs - 22 hs): ");
        String hora = sc.nextLine();

        Vuelos nuevoVuelo = new Vuelos(nroVuelo, idAvion, nroRuta, dia, hora);

        for (int i = 0; i < vuelos.length; i++) {
            for (int j = 0; j < vuelos[i].length; j++) {
                if (vuelos[i][j] != null && vuelos[i][j].getCodigoVuelo().equalsIgnoreCase(nroVuelo)) {
                    System.out.println("El vuelo ya se encuentra cargado (mismo código).");
                }
            }
        }

        int fila    = convertirDiaAIndice(dia);    
        int columna = convertirHoraAIndice(hora);  

        if (vuelos[fila][columna] != null) {
            System.out.println("Ya existe un vuelo para ese dia y horario.");
        }else{
            vuelos[fila][columna] = nuevoVuelo;
            System.out.println("Vuelo cargado exitosamente.");
        }

        
    }

    private static int convertirDiaAIndice(String dia) {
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
            throw new IllegalArgumentException("Dia invalido: " + dia);
    }
}

    private static final int HORA_MINIMA = 8;  

    private static int convertirHoraAIndice(String hora) {
        int h = Integer.parseInt(hora.substring(0, 2)); 
        int indice = h - HORA_MINIMA;
        return indice; 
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
    public static void vueloRealizado(Vuelos vuelos [][], Aviones aviones [], Ruta rutas [], Scanner sc) {
        System.out.println("Ingrese el numero de vuelo realizado: ");
        String nroVuelo = sc.nextLine().trim().toUpperCase();
        boolean vueloEncontrado = false;
        for (int i = 0; i < vuelos.length; i++) {
            for (int j = 0; j < vuelos[i].length; j++) {
                if (vuelos[i][j] != null && vuelos[i][j].getCodigoVuelo().equals(nroVuelo)) {
                    vueloEncontrado = true;
                    if (vuelos[i][j].isRealizado() == true) {
                        System.out.println("El vuelo ya fue registrado como realizado.");
                    } else {
                        vuelos[i][j].setRealizado(true);
                        Aviones avion = buscarAvionesPorIdentificacion(aviones, vuelos[i][j].getIdentificacionAvion());
                        Ruta ruta = buscarRutaPorNro(rutas, vuelos[i][j].getNroRuta());
                        if (avion != null && ruta != null) {
                            avion.setCantidadVuelos(avion.getCantidadVuelos() + 1);
                            avion.setKmRecorridos(avion.getKmRecorridos() + (int) ruta.getDistanciaKm());
                            System.out.println("Vuelo registrado como realizado exitosamente.");
                            System.out.println(avion.toString());
                        } else {
                            System.out.println("Error al actualizar los datos del avion o la ruta.");
                        }
                    }
                }
            }
        }
        if (!vueloEncontrado) {
            System.out.println("El vuelo no se encuentra registrado.");
        }
    }

   // Punto 5 (Promedio semanal de pasajeros)
    public static int pasajerosSemanales(Vuelos vuelos[][], Aviones aviones[], int i, int j) {
        int totalPasajeros = 0;
        if (i < vuelos.length) {
            if (j < vuelos[i].length) {
                if (vuelos[i][j] != null) {
                    Aviones avion = buscarAvionesPorIdentificacion(aviones, vuelos[i][j].getIdentificacionAvion());
                    if (avion != null) {
                        totalPasajeros += avion.getCantidadAsientos();
                    }
                }
                totalPasajeros += pasajerosSemanales(vuelos, aviones, i, j + 1);
            } else {
                totalPasajeros += pasajerosSemanales(vuelos, aviones, i + 1, 0);
            }
        }
        return totalPasajeros;
    }


    public static int promedioSemanalDePasajeros(Vuelos vuelos [][], Aviones aviones []){
        int totalPasajeros = pasajerosSemanales(vuelos, aviones, 0, 0);
        return totalPasajeros / 7;
    }

    //Punto 6 (Ordenar vuelos por la distancia)
    public static void ordenarVuelosPorDistancia(Vuelos[][] cronograma, Ruta[] rutas, Scanner sc) {
        System.out.print("Ingrese el dia para listar los vuelos: ");
        String dia = sc.nextLine();

        if (!diaValido(dia)) {
            System.out.println("Dia invalido.");
            return;
        }

        int fila = convertirDiaAIndice(dia);

        int cantVuelosDia = 0;
        for (int j = 0; j < cronograma[fila].length; j++) {
            if (cronograma[fila][j] != null) {
                cantVuelosDia++;
            }
        }

        if (cantVuelosDia == 0) {
            System.out.println("No hay vuelos para ese dia.");
            return;
        }

        Vuelos[] vuelosDia = new Vuelos[cantVuelosDia];
        int k = 0;
        for (int j = 0; j < cronograma[fila].length; j++) {
            if (cronograma[fila][j] != null) {
                vuelosDia[k] = cronograma[fila][j];
                k++;
            }
        }

        for (int i = 0; i < vuelosDia.length - 1; i++) {
            int posMin = i;
            for (int j = i + 1; j < vuelosDia.length; j++) {

                int distJ   = obtenerDistanciaDeVuelo(vuelosDia[j], rutas);
                int distMin = obtenerDistanciaDeVuelo(vuelosDia[posMin], rutas);

                if (distJ < distMin) {
                    posMin = j;
                }
            }

            if (posMin != i) {
                Vuelos aux = vuelosDia[i];
                vuelosDia[i] = vuelosDia[posMin];
                vuelosDia[posMin] = aux;
            }
        }

        String nombreArchivo = "Vuelos_" + dia.trim() + ".txt";

        java.io.PrintWriter pw = null;
        try {
            pw = new java.io.PrintWriter(new java.io.FileWriter(nombreArchivo));

            pw.println("Vuelos del dia " + dia + " ordenados por distancia (km) ascendente:");
            pw.println("Codigo;Avion;Ruta;DistanciaKm");

            for (int i = 0; i < vuelosDia.length; i++) {
                Vuelos v = vuelosDia[i];
                int distancia = obtenerDistanciaDeVuelo(v, rutas);
                pw.println(v.getCodigoVuelo() + ";" +
                        v.getIdentificacionAvion() + ";" +
                        v.getNroRuta() + ";" +
                        distancia);
            }

            System.out.println("Archivo \"" + nombreArchivo + "\" generado correctamente.");

        } catch (java.io.IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }
    
    // Devuelve la distancia (km) de la ruta asociada al vuelo.
    // Si no encuentra la ruta, devuelve 0.
    private static int obtenerDistanciaDeVuelo(Vuelos vuelo, Ruta[] rutas) {
        Ruta r = buscarRutaPorNro(rutas, vuelo.getNroRuta());
        if (r != null) {
            // suponiendo que getDistanciaKm() devuelve int o double
            return (int) r.getDistanciaKm();
        } else {
            return 0;
        }
    }



    //Punto 7 (Mostrar los datos de un avion dado)
    public static void mostrarDatosAvion(Aviones aviones [], Scanner sc) {
        System.out.println("Ingrese la identificacion del avion: ");
        String idAvion = sc.nextLine();
        idAvion = idAvion.trim().toUpperCase();
        Aviones avion = buscarAvionesPorIdentificacion(aviones, idAvion);
        if (avion != null) {
            System.out.println(avion.toString());
        } else {
            System.out.println("El avion no se encuentra registrado.");
        }
    } 

    //Punto 8 (Vuelos en un rango de distancia)
    public static Vuelos [] vuelosDistancia(int distanciaMenor, int distanciaMayor, Vuelos vuelos [][], Ruta rutas []) {
        Vuelos vuelosEnRango [] = new Vuelos [50];
        int k = 0;
        for (int i = 0; i < vuelos.length; i++) {
            for (int j = 0; j < vuelos[i].length; j++) {
                if (vuelos[i][j] != null) {
                    Ruta ruta = buscarRutaPorNro(rutas, vuelos[i][j].getNroRuta());
                    if (ruta != null) {
                        int distancia = (int) ruta.getDistanciaKm();
                        if (distancia >= distanciaMenor && distancia <= distanciaMayor) {
                            //Agregar vuelo al arreglo de vuelos en rango
                            if (k <= vuelosEnRango.length) {
                                vuelosEnRango [k] = vuelos [i][j];
                                k++;
                            }else{
                                System.out.println("Se ha alcanzado el maximo de vuelos en el rango de distancia.");
                            }
                            
                        }
                    }
                }
            }
        }
        return vuelosEnRango;
    }

    //Punto 9 (Cantidad de vuelos sin horario asignado)
    public static int vueloSinHorario(Vuelos[][] vuelos, int i, int j) {
        int cantidad = 0;
        if (j < vuelos[0].length) {
            if (i < vuelos.length) {
                if (vuelos[i][j] == null) {
                    cantidad = vueloSinHorario(vuelos, i + 1, j) + 1;
                } else {
                    cantidad = vueloSinHorario(vuelos, i + 1, j);
                }
            } else {
                cantidad = vueloSinHorario(vuelos, 0, j + 1);
            }
        }

        return cantidad;
    }


    //Punto 10 (Vuelos internacionales por dia)
    public static void vuelosInternacionalesPorDia(Vuelos vuelos [][], Ruta rutas []){
        for(int i = 0; i < vuelos.length; i++){
            int j = 0;
            boolean vueloInternacional = false;
            while (!vueloInternacional && j < vuelos[i].length){ 
                if (vuelos[i][j] != null){
                    String nroRuta = vuelos[i][j].getNroRuta();
                    Ruta ruta = buscarRutaPorNro(rutas, nroRuta);
                    if (ruta != null && ruta.esInternacional() == true) {
                        vueloInternacional = true;
                        System.out.println("El "+vuelos[i][j].getDia()+" el primer vuelo internacional es a las: "+vuelos[i][j].getHora());
                    }
                }
                j++;
            }
            if (!vueloInternacional && vuelos[i][j] != null) {
                System.out.println("El "+vuelos[i][j].getDia()+" no hay vuelos internacionales.");
            }
        }
    }
}

