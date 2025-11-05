package org.florez;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Triqui {

    private static final char JUGADOR_HUMANO = 'X';
    private static final char JUGADOR_IA = 'O';

    public void generarPosibilidades(Nodo_nario actual, char turno) {
        char estado = actual.valor.verificarEstado();

        if (estado != 'N') {
            return;
        }

        for (int[] celda : actual.valor.getCeldasVacias()) {
            Tablero nuevoTablero = actual.valor.clonar();
            nuevoTablero.hacerMovimiento(celda[0], celda[1], turno);
            Nodo_nario nuevoHijo = new Nodo_nario(nuevoTablero);
            actual.agregarHijo(nuevoHijo);

            char proximoTurno = (turno == JUGADOR_HUMANO) ? JUGADOR_IA : JUGADOR_HUMANO;
            generarPosibilidades(nuevoHijo, proximoTurno);
        }
    }

    private boolean verificarFinDeJuego(Nodo_nario nodo) {
        char estado = nodo.valor.verificarEstado();

        if (estado != 'N') {
            nodo.valor.imprimirTablero();
            if (estado == 'E') {
                System.out.println("¡Es un empate!");
            } else {
                System.out.println("¡El ganador es " + estado + "!");
            }
            return true;
        }
        return false;
    }

    private Nodo_nario encontrarMejorMovimiento(Nodo_nario nodoActual) {
        int mejorPuntuacion = Integer.MIN_VALUE;
        Nodo_nario mejorMovimiento = null;
        if (nodoActual.hijos.isEmpty()) {
            return nodoActual;
        }
        for (Nodo_nario hijo : nodoActual.hijos) {
            int puntuacion = minimax(hijo, false);
            if (puntuacion > mejorPuntuacion) {
                mejorPuntuacion = puntuacion;
                mejorMovimiento = hijo;
            }
        }
        return mejorMovimiento;
    }

    private int minimax(Nodo_nario nodo, boolean esMaximizador) {
        char estado = nodo.valor.verificarEstado();
        if (estado == JUGADOR_IA) return 10;
        if (estado == JUGADOR_HUMANO) return -10;
        if (estado == 'E') return 0;
        if (esMaximizador) {
            int mejorPuntuacion = Integer.MIN_VALUE;
            for (Nodo_nario hijo : nodo.hijos) {
                mejorPuntuacion = Math.max(mejorPuntuacion, minimax(hijo, false));
            }
            return mejorPuntuacion;
        } else { // Minimizador
            int mejorPuntuacion = Integer.MAX_VALUE;
            for (Nodo_nario hijo : nodo.hijos) {
                mejorPuntuacion = Math.min(mejorPuntuacion, minimax(hijo, true));
            }
            return mejorPuntuacion;
        }
    }

    public void jugar() {
        Scanner scanner = new Scanner(System.in);
        Nodo_nario nodoJuegoActual = new Nodo_nario(new Tablero());
        System.out.println("¡Bienvenido al Triqui! Juegas como 'X'.");
        while (true) {
            nodoJuegoActual.valor.imprimirTablero();
            // --- TURNO DEL HUMANO ---
            System.out.println("Es tu turno (X).");
            int fila, col;
            while (true) {
                try {
                    System.out.print("Ingresa la fila (0-2): ");
                    fila = scanner.nextInt();
                    System.out.print("Ingresa la columna (0-2): ");
                    col = scanner.nextInt();
                    if (fila >= 0 && fila < 3 && col >= 0 && col < 3 && nodoJuegoActual.valor.tablero[fila][col] == '-') {
                        break;
                    } else {
                        System.out.println("Movimiento inválido. Inténtalo de nuevo.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida. Por favor ingresa números.");
                    scanner.next(); // Limpiar buffer
                }
            }

            Tablero tableroPostHumano = nodoJuegoActual.valor.clonar();
            tableroPostHumano.hacerMovimiento(fila, col, JUGADOR_HUMANO);
            nodoJuegoActual = new Nodo_nario(tableroPostHumano);
            // Verificar estado del juego tras el movimiento del humano
            if (verificarFinDeJuego(nodoJuegoActual)) break;
            // --- TURNO DE LA IA ---
            System.out.println("Turno de la IA (O), pensando...");

            // 1. Generar el sub-árbol de posibilidades A PARTIR del estado actual.
            generarPosibilidades(nodoJuegoActual, JUGADOR_IA);
            // 2. Encontrar el mejor movimiento usando Minimax sobre el árbol recién generado.
            nodoJuegoActual = encontrarMejorMovimiento(nodoJuegoActual);
            System.out.println("La IA jugó.");
            // Verificar estado del juego tras el movimiento de la IA
            if (verificarFinDeJuego(nodoJuegoActual)) break;
        }
        scanner.close();
    }
}