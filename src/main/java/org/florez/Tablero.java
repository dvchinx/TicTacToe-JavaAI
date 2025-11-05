package org.florez;

import java.util.ArrayList;
import java.util.List;

public class Tablero {

    public char[][] tablero;

    public Tablero () {
        this.tablero = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // '-' representa casilla vacía
                this.tablero[i][j] = '-';
            }
        }
    }

    public List<int[]> getCeldasVacias() {
        List<int[]> celdasVacias = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (this.tablero[i][j] == '-') {
                    celdasVacias.add(new int[] { i, j });
                }
            }
        }
        return celdasVacias;
    }

    public void hacerMovimiento(int fila, int col, char jugador) {
        if (tablero[fila][col] == '-') {
            this.tablero[fila][col] = jugador;
        }
    }

    public char verificarEstado(){
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] != '-' && tablero[i][0] == tablero[i][1]
            && tablero[i][1] == tablero[i][2]) {
                return tablero[i][0];
            }

            if (tablero[0][i] != '-' && tablero[0][i] == tablero[1][i]
            && tablero[1][i] == tablero[2][i]) {
                return tablero[0][i];
            }
        }

        if (tablero[0][0] != '-' && tablero[0][0] == tablero[1][1]
        && tablero[1][1] == tablero[2][2]) {
            return tablero[0][0];
        }

        if (tablero[0][2] != '-' && tablero[0][2] == tablero[1][1]
        && tablero[1][1] == tablero[2][0]) {
            return tablero[0][2];
        }

        // Verificar si hay empate (no hay celdas vacias)
        if (getCeldasVacias().isEmpty()) {
            return 'E'; // Empate
        }

        // EL juego continua
        return 'N'; // Nada
    }

    public void imprimirTablero() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(this.tablero[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public Tablero clonar() {
        Tablero nuevoTablero = new Tablero();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                nuevoTablero.tablero[i][j] = this.tablero[i][j];
            }
        }
        return nuevoTablero;
    }


}
