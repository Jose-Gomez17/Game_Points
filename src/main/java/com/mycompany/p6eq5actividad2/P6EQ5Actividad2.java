
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p6eq5actividad2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Esta clase representa el juego del Gato, donde dos jugadores pueden competir
 */
public class P6EQ5Actividad2 {

    public static Scanner jp = new Scanner(System.in);
    public static int boletosDisponibles = 100; 
    public static List<String> resultados = new ArrayList<>(); 

    /**
     * Método principal que inicia el juego y gestiona la interacción con el usuario o admin

     */
    public static void main(String[] args) {
        DaJugador[] jugador = new DaJugador[2];
        System.out.println("Juego del Gato");
        
        for (int i = 0; i < 2; i++) {
            jugador[i] = new DaJugador();
            System.out.println("Ingresa el nombre del jugador " + (i + 1));
            jugador[i].setNombre(jp.nextLine());
        }

        boolean continuarJuego = true;

        while (continuarJuego) {
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Jugar\n2. Ver resultados de los juegos\n3. Ver o anadir boletos en la maquina (solo administrador)\n4. Redimir boletos ganados\n5. Salir");
            int opcion = jp.nextInt();
            jp.nextLine();

            switch (opcion) {
                case 1 -> DaJugador.Juego(jugador);
                case 2 -> mostrarResultados();
                case 3 -> añadirBoletos();
                case 4 -> redimirBoletosGanados(jugador);
                case 5 -> {
                    continuarJuego = false; 
                    System.out.println("Juego terminado.");
                }
                default -> System.out.println("Opcion invalida.");
            }
        }
    }

    /**
     * Método que permite al administrador añadir boletos a la máquina.
     */
    private static void añadirBoletos() {
        System.out.println("Introduce el numero de boletos a anadir (maximo 100):");
        int boletos = jp.nextInt();
        if (boletos + boletosDisponibles > 100) {
            System.out.println("No se puede exceder los 100 boletos en total.");
        } else {
            boletosDisponibles += boletos;
        }
    }

    /**
     * Método que muestra los resultados de los juegos jugados.
     */
    private static void mostrarResultados() {
        System.out.println("Resultados de los juegos:");
        if (resultados.isEmpty()) {
            System.out.println("No se han jugado juegos.");
        } else {
            for (String resultado : resultados) {
                System.out.println(resultado);
            }
        }
    }

    /**
     * Método que permite a un jugador regresar sus boletos ganados.
     *
     * @param jugadores arreglo de objetos DaJugador que representan a los jugadores.
     */
    private static void redimirBoletosGanados(DaJugador[] jugadores) {
        System.out.println("¿Qué jugador quiere redimir boletos ganados? (1 = " + jugadores[0].getNombre() + ", 2 = " + jugadores[1].getNombre() + "):");
        int jugadorSeleccionado = jp.nextInt() - 1;
        jp.nextLine();

        if (jugadorSeleccionado < 0 || jugadorSeleccionado >= jugadores.length) {
            System.out.println("Selección inválida.");
            return;
        }

        DaJugador jugador = jugadores[jugadorSeleccionado];
        int boletosGanados = jugador.getBoletosGanados(); 

        if (boletosGanados > 0) {
            System.out.println(jugador.getNombre() + " ha retirado " + boletosGanados);
            jugador.setBoletosGanados(0); 
        } else {
            System.out.println(jugador.getNombre() + " no tiene boletos ganados para redimir.");
        }
    }
}

/**
 * Esta clase representa a un jugador en el juego, con atributos como nombre,
 * bonos, racha ganadora y boletos ganados.
 */
class DaJugador {
    private String Nombre;
    private int Bono;
    private int rachaGanadora; 
    private int boletosGanados; 

    /**
     * Constructor de la clase DaJugador, inicializa el nombre y los boletos.
     */
    public DaJugador() {
        this.Nombre = "";
        this.Bono = 0;
        this.rachaGanadora = 0; 
        this.boletosGanados = 0; 
    }

    public String getNombre() {
        return Nombre;
    }


    public int getBono() {
        return Bono;
    }


    public int getBoletosGanados() {
        return boletosGanados; 
    }


    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }


    public void setBono(int Bono) {
        this.Bono = Bono;
    }

    public void setBoletosGanados(int boletos) {
        this.boletosGanados = boletos; 
    }

    public int getRachaGanadora() {
        return rachaGanadora;
    }

    public void setRachaGanadora(int rachaGanadora) {
        this.rachaGanadora = rachaGanadora;
    }

    /**
     * Método que gestiona el juego entre los dos jugadores.
     */
    public static void Juego(DaJugador[] jugador) {
        boolean continuarJuego = true;

        while (continuarJuego) {
            System.out.println("¿Quien gano el juego? (1 = " + jugador[0].getNombre() + ", 2 = " + jugador[1].getNombre() + ", 0 = Volver al menu principal):");
            int ganador = P6EQ5Actividad2.jp.nextInt();

            if (ganador == 0) {
                continuarJuego = false; 
                System.out.println("Regresando al menu principal.");
                break;
            }

            if (!verificarBoletos(5)) {
                System.out.println("No hay suficientes boletos. El administrador necesita añadir mas boletos.");
                break;
            }

            if (ganador == 1) {
                repartirBoletos(jugador[0], jugador[1]);
                P6EQ5Actividad2.resultados.add(jugador[0].getNombre() + " gano y ahora tiene " + jugador[0].getBono() + " boletos.");
            } else if (ganador == 2) {
                repartirBoletos(jugador[1], jugador[0]);
                P6EQ5Actividad2.resultados.add(jugador[1].getNombre() + " gano y ahora tiene " + jugador[1].getBono() + " boletos.");
            } else {
                System.out.println("Entrada inválida.");
            }
        }
    }

    /**
     * Método que verifica si hay suficientes boletos disponibles.
     *
     * @param boletosNecesarios la cantidad de boletos necesarios.
     * @return true si hay suficientes boletos, false en caso contrario.
     */
    private static boolean verificarBoletos(int boletosNecesarios) {
        return P6EQ5Actividad2.boletosDisponibles >= boletosNecesarios;
    }

    /**
     * Método que reparte los boletos entre el ganador y el perdedor.
     *
     * @param ganador el jugador que ganó el juego.
     * @param perdedor el jugador que perdió el juego.
     */
    private static void repartirBoletos(DaJugador ganador, DaJugador perdedor) {
        if (P6EQ5Actividad2.boletosDisponibles >= 6) {
            ganador.setBono(ganador.getBono() + 5);
            perdedor.setBono(perdedor.getBono() + 1);
            P6EQ5Actividad2.boletosDisponibles -= 6;

            ganador.setRachaGanadora(ganador.getRachaGanadora() + 1);
            perdedor.setRachaGanadora(0); 

            manejarRacha(ganador);
            ganador.setBoletosGanados(ganador.getBoletosGanados() + 5); 

            System.out.println(ganador.getNombre() + " gano y ahora tiene " + ganador.getBono() + " boletos.");
            System.out.println(perdedor.getNombre() + " ahora tiene " + perdedor.getBono() + " boletos.");
            System.out.println("Boletos restantes en la maquina: " + P6EQ5Actividad2.boletosDisponibles + "\n");
        } else {
            System.out.println("No hay suficientes boletos en la máquina para continuar. El administrador debe añadir mas.");
        }
    }

    /**
     * Método que gestiona la racha ganadora del jugador.
     *
     * @param jugador el jugador cuya racha ganadora se gestiona.
     */
    private static void manejarRacha(DaJugador jugador) {
        int racha = jugador.getRachaGanadora();

        if (racha == 3 && verificarBoletos(2)) {
            jugador.setBono(jugador.getBono() + 2); 
            P6EQ5Actividad2.boletosDisponibles -= 2;
        } else if (racha == 5 && verificarBoletos(4)) {
            jugador.setBono(jugador.getBono() + 4); 
            P6EQ5Actividad2.boletosDisponibles -= 4;
        } else if (racha == 7 && verificarBoletos(57)) {
            jugador.setBono(jugador.getBono() + 7 + 50); 
            P6EQ5Actividad2.boletosDisponibles -= 57;
            System.out.println(jugador.getNombre());
        }
    }
}