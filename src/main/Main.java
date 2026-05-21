package main;

import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    static mundial[] mundiales = new mundial[10];
    static jugador[] jugadores = new jugador[10];

    static int contadorMundiales = 0;
    static int contadorJugadores = 0;

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = mostrarMenu();
        } while (opcion != 6);
    }

    public static int mostrarMenu() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Crear mundial");
        System.out.println("2. Crear jugador");
        System.out.println("3. Crear seleccion");
        System.out.println("4. Ver jugadores");
        System.out.println("5. Ver mundiales");
        System.out.println("6. Salir");
        System.out.print("Ingrese una opcion: ");
        int opcion = leerEntero();
        switch (opcion) {
            case 1:
                crearMundial();
                break;
            case 2:
                crearJugador();
                break;
            case 3:
                crearSeleccion();
                break;
            case 4:
                verJugadores();
                break;
            case 5:
                verMundiales();
                break;
            case 6:
                System.out.println("GRACIAS POR USAR EL PROGRAMA DEL MUNDIAL");
                break;
            default:
                System.out.println("Ingrese una opcion valida");
                break;
        }
        return opcion;
    }

    public static void crearMundial() {
        System.out.println("--- CREAR MUNDIAL ---");
        if (contadorMundiales >= mundiales.length) {
            System.out.println("Ya no se pueden registrar mas mundiales.");
            return;
        }
        System.out.print("Nombre del mundial: ");
        String nombre = teclado.nextLine();
        System.out.print("Anio del mundial: ");
        int anio = leerEntero();
        System.out.print("Pais sede: ");
        String paisSede = teclado.nextLine();
        mundiales[contadorMundiales] = new mundial(nombre, anio, paisSede);
        contadorMundiales++;
        System.out.println("Mundial creado correctamente.");
    }

    public static void crearJugador() {
        System.out.println("--- CREAR JUGADOR ---");
        if (contadorJugadores >= jugadores.length) {
            System.out.println("Ya no se pueden registrar mas jugadores.");
            return;
        }
        System.out.print("Nombre del jugador: ");
        String nombre = teclado.nextLine();
        System.out.print("Edad: ");
        int edad = leerEntero();
        System.out.print("DPI: ");
        int dpi = leerEntero();
        System.out.print("Telefono: ");
        String telefono = teclado.nextLine();
        System.out.print("Numero de camisa: ");
        int numCamisa = leerEntero();
        System.out.print("Seleccion: ");
        String seleccion = teclado.nextLine();
        System.out.print("Pais: ");
        String pais = teclado.nextLine();
        jugadores[contadorJugadores] = new jugador(numCamisa, seleccion, pais, nombre, edad, dpi, telefono);
        contadorJugadores++;
        System.out.println("Jugador creado correctamente.");
    }

public static void crearSeleccion() {
    System.out.println("--- CREAR SELECCION ---");
    System.out.print("Nombre de la seleccion: ");
    String nombre = teclado.nextLine();
    System.out.print("Pais: ");
    String pais = teclado.nextLine();
    System.out.print("Entrenador: ");
    String entrenador = teclado.nextLine();
    seleccion s = new seleccion(nombre, pais, entrenador);
    System.out.println("Seleccion creada correctamente.");
}

    public static void verJugadores() {
        System.out.println("--- LISTA DE JUGADORES ---");
        if (contadorJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
        } else {
            for (int i = 0; i < contadorJugadores; i++) {
                System.out.println((i + 1) + ". " + jugadores[i]);
            }
        }
    }

    public static void verMundiales() {
        System.out.println("--- LISTA DE MUNDIALES ---");
        if (contadorMundiales == 0) {
            System.out.println("No hay mundiales registrados.");
        } else {
            for (int i = 0; i < contadorMundiales; i++) {
                System.out.println((i + 1) + ". " + mundiales[i]);
            }
        }
    }

    public static int leerEntero() {
        while (true) {
            try {
                int numero = Integer.parseInt(teclado.nextLine());
                return numero;
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero valido: ");
            }
        }
    }
}