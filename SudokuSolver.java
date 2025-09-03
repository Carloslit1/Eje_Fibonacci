/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

public class SudokuSolver {
    private int[][] tablero = {
        // 0 representa vacío
        {0,0,0, 2,6,0, 7,0,1},
        {6,8,0, 0,7,0, 0,9,0},
        {1,9,0, 0,0,4, 5,0,0},

        {8,2,0, 1,0,0, 0,4,0},
        {0,0,4, 6,0,2, 9,0,0},
        {0,5,0, 0,0,3, 0,2,8},

        {0,0,9, 3,0,0, 0,7,4},
        {0,4,0, 0,5,0, 0,3,6},
        {7,0,3, 0,1,8, 0,0,0}
    };

    // Intenta resolver el tablero completo (recursivo)
    public boolean resolver() {
        for (int fila = 0; fila < 9; fila++) {
            for (int col = 0; col < 9; col++) {
                if (tablero[fila][col] == 0) { // celda vacía
                    for (int num = 1; num <= 9; num++) {
                        if (esValido(fila, col, num)) {
                            tablero[fila][col] = num;   // intento
                            if (resolver()) return true; // sigo recursivo
                            tablero[fila][col] = 0;      // backtrack
                        }
                    }
                    return false; // no hay número válido aquí
                }
            }
        }
        return true; // no quedan vacíos => resuelto
    }

    // Revisa fila, columna y subcuadro 3x3
    private boolean esValido(int fila, int col, int num) {
        // fila
        for (int c = 0; c < 9; c++) if (tablero[fila][c] == num) return false;
        // columna
        for (int f = 0; f < 9; f++) if (tablero[f][col] == num) return false;
        // 3x3
        int rf = (fila / 3) * 3, rc = (col / 3) * 3;
        for (int f = rf; f < rf + 3; f++)
            for (int c = rc; c < rc + 3; c++)
                if (tablero[f][c] == num) return false;
        return true;
    }

    // Imprime el tablero
    public void imprimir() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) System.out.println("------+-------+------");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Main de prueba
    public static void main(String[] args) {
        SudokuSolver s = new SudokuSolver();
        System.out.println("Tablero inicial:");
        s.imprimir();
        if (s.resolver()) {
            System.out.println("\nResuelto:");
            s.imprimir();
        } else {
            System.out.println("No se pudo resolver.");
        }
    }
}
