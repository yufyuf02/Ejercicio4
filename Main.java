// Autora: Yu-Fong Chen
// Fecha: 28/09/2025
// Descripción: RPG

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    private static ArrayList<String> registroAcciones = new ArrayList<>();
    
    public static void main(String[] args) {
        
        System.out.println("*** BIENVENIDO A OSITOS RPG ***");
        boolean unaRondaMas = true;
        
        while (unaRondaMas) {

            // Crea al jugador
            Jugador jugador = crearJugador();
            
            // Genera los enemigos
            ArrayList<Combatiente> enemigos = generarEnemigos();
            
            // Inicia la batalla
            inicioBatalla(jugador, enemigos);
            
            // Ver si inicia otra ronda
            unaRondaMas = preguntarOtraRonda();
        }
        
        System.out.println("¡Gracias por jugar :3!");
        scanner.close();
    }
    
    // *** Crea al jugador ***
    private static Jugador crearJugador() {
        
        System.out.println("\n*** CREACIÓN DE PERSONAJE ***");

        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        System.out.println("Clases disponibles:");
        System.out.println("(1) Guerrero (Vida y ataque altos, pocos items)");
        System.out.println("(2) Explorador (Vida y ataque normales, muchos items)");
        System.out.print("¿Qué clase eliges? ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpia el buffer
        
        if (opcion == 1) {
            return new Guerrero(nombre);
        } else {
            return new Explorador(nombre);
        }
    }
    
    // *** Genera los enemigos ***
    private static ArrayList<Combatiente> generarEnemigos() {
        ArrayList<Combatiente> enemigos = new ArrayList<>();
        int cantidad = random.nextInt(3) + 1; // Entre 1 a 3 enemigos
        
        for (int i = 0; i < cantidad; i++) {
            if (random.nextBoolean()) {
                enemigos.add(new Osito("Osito " + (i + 1)));
            } else {
                enemigos.add(new Osote("Osote " + (i + 1)));
            }
        }
        return enemigos;
    }

    // ** Funcionamiento de la batalla ***
    private static void inicioBatalla(Jugador jugador, ArrayList<Combatiente> enemigos) {
        System.out.println("\n*** ¡COMIENZA LA BATALLA! ***");
        
        // Mensajes de inicio de todos los combatientes
        System.out.println(jugador.mensajeInicio());
        for (Combatiente enemigo : enemigos) {
            System.out.println(enemigo.mensajeInicio());
        }
        
        // Bucle principal de la batalla
        while (jugador.estaVivo() && hayEnemigosVivos(enemigos)) {  // Mientras esten vivos ambos el jugador o enemigos...
            estadoBatalla(jugador, enemigos);                       // Mostrar los estados del jugador, de los enemigos vivos y también las acciones que han ocurrido.
            turnoJugador(jugador, enemigos);                        // Da al jugador opciones para su turno.
            if (!hayEnemigosVivos(enemigos)) break;
            turnoEnemigos(jugador, enemigos);
        }
        concluirBatalla(jugador, enemigos);
    }
    
    private static void estadoBatalla(Jugador jugador, ArrayList<Combatiente> enemigos) {
        
        // Estados del jugador y enemigos vivos
        System.out.println("\n*** ESTADOS ACTUALES ***");
        System.out.println(jugador.getStatus());
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                System.out.println(enemigo.getStatus());
            }
        }
        // Registro de acciones
        System.out.println("\n*** ÚLTIMAS ACCIONES ***");
        int inicio = Math.max(0, registroAcciones.size() - 3);
        for (int i = inicio; i < registroAcciones.size(); i++) {
            System.out.println(registroAcciones.get(i));
        }
    }
    
    // *** Turno del jugador ***
    private static void turnoJugador(Jugador jugador, ArrayList<Combatiente> enemigos) {
        System.out.println("\n*** TURNO DE " + jugador.getNombre().toUpperCase() + " ***");
        System.out.println("(1) Atacar");
        System.out.println("(2) Habilidad Especial");
        System.out.println("(3) Usar item");
        System.out.println("(4) Pasar turno");
        System.out.print("Elige una acción: ");
        int opcion = scanner.nextInt();
        String resultado = "";
        
        switch (opcion) {
            case 1: // Elige un objetivo y lo ataca
                Combatiente objetivo = elegirObjetivo(enemigos);
                if (objetivo != null) {
                    resultado = jugador.atacar(objetivo);
                }
                break;
            case 2: // Elige objetivo y su habilidad especial
                Combatiente objetivoHabilidad = elegirObjetivo(enemigos);
                if (objetivoHabilidad != null) {
                    resultado = jugador.habEsp(objetivoHabilidad);
                }
                break;
            case 3: // Usar item
                resultado = usarItem(jugador, enemigos);
                break;
            case 4: // Pasa su turno
                resultado = jugador.getNombre() + " pasa su turno.";
                break;
            default:
                resultado = "Acción no es válida, pierdes el turno.";
        }
        
        System.out.println(resultado);
        registrarAccion(resultado);
    }

    // Para usar los items
    private static String usarItem(Jugador jugador, ArrayList<Combatiente> enemigos) {
        System.out.println(jugador.mostrarItems());
        System.out.print("Elige un item: ");
        int itemIndex = scanner.nextInt() - 1;

        // Ver que el item exista
        if (itemIndex < 0 || itemIndex >= jugador.getCantItems()) {
        return "¡Item no válido!";
        }

        System.out.println("¿Sobre quién usas el item?");
        System.out.println("(1) Sobre tí");
        System.out.println("(2) Sobre un enemigo");
        int opcion = scanner.nextInt();

        Combatiente objetivo;
        if (opcion == 1) {
            objetivo = jugador;
        } else {
            objetivo = elegirObjetivo(enemigos);
        if (objetivo == null) return "No se pudo usar el item";
        }

        Item itemSeleccionado = jugador.getItem(itemIndex);
        if (itemSeleccionado != null) {
            return itemSeleccionado.usar(objetivo);
        }
        return "Error al usar el item";
    }
    
    private static Combatiente elegirObjetivo(ArrayList<Combatiente> enemigos) {

        // Chequea si hay enemigos vivos
        ArrayList<Combatiente> enemigosVivos = new ArrayList<>();
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                enemigosVivos.add(enemigo);
            }
        }
        if (enemigosVivos.isEmpty()) {
            System.out.println("¡No hay enemigos vivos!");
            return null;
        }
        
        // Elige objetivo de los enemigos vivos
        for (int i = 0; i < enemigosVivos.size(); i++) {
            System.out.println("(" + (i + 1) + ") " + enemigosVivos.get(i).getStatus());
        }
        System.out.print("Elige un objetivo: ");
        int opcion = scanner.nextInt();
        if (opcion >= 1 && opcion <= enemigosVivos.size()) {
            return enemigosVivos.get(opcion - 1);
        }
        System.out.println("Objetivo no válido");
        return null;
    }
    
    // *** Turno de los enemigos ***
    private static void turnoEnemigos(Jugador jugador, ArrayList<Combatiente> enemigos) {
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo() && jugador.estaVivo()) {
                System.out.println("\n*** TURNO DE " + enemigo.getNombre().toUpperCase() + " ***");
                
                // Enemigos atacan al jugador (IA simple)
                String resultado = enemigo.atacar(jugador);
                System.out.println(resultado);
                registrarAccion(resultado);
                
                // Pausa para legibilidad
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
        }
    }
    
    private static boolean hayEnemigosVivos(ArrayList<Combatiente> enemigos) {
        for (Combatiente enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                return true;
            }
        }
        return false;
    }
    
    // *** Conclusión de la batalla ***
    private static void concluirBatalla(Jugador jugador, ArrayList<Combatiente> enemigos) {
        System.out.println("\n*** FIN DE LA BATALLA ***");
        
        // Mostrar los mensajes de muerte de los enemigos
        for (Combatiente enemigo : enemigos) {
            if (!enemigo.estaVivo()) {
                System.out.println(enemigo.mensajeMuerte());
            }
            
        if (jugador.estaVivo()) {
            System.out.println(jugador.mensajeVictoria());
            System.out.println("¡GANASTE!");
        } else {
            System.out.println(jugador.mensajeMuerte());
            System.out.println("PERDISTE :()");
        }
        
        }
    }
    
    // Registra las acciones de la batalla
    private static void registrarAccion(String accion) {
        registroAcciones.add(accion);
        // Mantiene solo las últimas 10 acciones
        if (registroAcciones.size() > 10) {
            registroAcciones.remove(0);
        }
    }
    
    private static boolean preguntarOtraRonda() {
        System.out.print("\n¿Quieres jugar otra batalla? ");
        System.out.print("(1) Sí o (2) No: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();             // Limpia el buffer
        registroAcciones.clear();       // Limpiar el registro para una nueva batalla
        return opcion == 1;
    }
}