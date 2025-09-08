

public class Main {
    // 1. Sucesión de fibonacci
    public static int fibonacci(int n) {
        // Caso base
        if (n<=1) {
            return n;
        }else {
        // Si es un número mayor a uno se suman los dos últimos.
        return fibonacci(n-1) + (fibonacci(n - 2));
}
    }

    // Suma de subconjuntos
    static boolean SubsetSumPrincipal(int[] arreglo, int n, int obj) {
        // Casos base
        if (obj == 0)
            return true;
        if (n == 0)
            return false;

        // Se ignora el ultimo elemento si es mayor al objetivo
        if (arreglo[n - 1] > obj) {
            return SubsetSumPrincipal(arreglo, n - 1, obj);
        }
        // Se checan las posibilidades de sí se ignora de nuevo el elemento o si se toma en cuenta, hasta que se llegue
        // a los casos base al terminar de recorrer el arreglo dado.
        return SubsetSumPrincipal(arreglo, n - 1, obj) || SubsetSumPrincipal(arreglo, n - 1, obj - arreglo[n - 1]);

    }

    // Método para sacar la longitud del arreglo a sumar.
    static boolean SubsetSum(int[] arreglo, int sum) {
        return SubsetSumPrincipal(arreglo, arreglo.length, sum);
    }


    // 3. Backtracking para resolver sudoku.
    // Se globaliza la variable que contiene el tamaño del tablero. (Es de nueve números por fila así como por columna).
    static final int N = 9;
    // Método para checar si se puede insertar un número
    private static boolean insertar(int[][] board, int fila, int columna, int num) {
        // Revisa toda la fila para saber si el número ya fue puesto.
        for (int x = 0; x < N; x++) {
            if (board[fila][x] == num) return false;}

        // Revisa toda la columna.
        for (int x = 0; x < N; x++) {
            if (board[x][columna] == num) return false; }

        // Revisa el cuadro de 3x3 que se dividen dentro del sudoku.
        int cuadroFila = fila - fila % 3;
        int cuadroColumna = columna - columna % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + cuadroFila][j + cuadroColumna] == num) return false; }
        }
        return true;
    }

    public static boolean resolverSudoku(int[][] board) {
            for (int fila = 0; fila < N; fila++) {
                for (int col = 0; col < N; col++) {
                    // Se busca una celda que esté vacía
                    if (board[fila][col] == 0) {
                        // Se intentan introducir los números del 1 al 9.
                        for (int num = 1; num <= 9; num++) {
                            if (insertar(board, fila, col, num)) {
                                board[fila][col] = num;
                                // Se vuelve a llamar la función para seguir con las demás casillas por llenar.
                                if (resolverSudoku(board)) {
                                    return true;
                                }
                                // Si hubo una excepción se quita el número que se intentó introducir.
                                board[fila][col] = 0;
                            }
                        }
                        // Si no se pudo introducir ningún número en esa celda, se regresa a la celda previa.
                        return false; // No hay número válido
                    }
                }
            }
            // Al haber salido de todos los bucles significa que el sudoku ha podido ser resuelto.
            return true;
        }

        // Método para imprimir el tablero
        public static void mostrarTablero(int[][] tablero) {
            for (int fila = 0; fila < N; fila++) {
                for (int columna = 0; columna < N; columna++) {
                    System.out.print(tablero[fila][columna] + " ");
                }
                System.out.println();
            }
        }


    public static void main(String[] args) {
        // Se busca el décimo número de la secuencia de fibonacci (34)
        System.out.println(fibonacci(9));

        // Arreglo para checar si hay alguna suma entre ellos que de el número a buscar.
        int[] numeros = {1, 2, 3, 4};
        System.out.println(SubsetSum(numeros, 1));
        System.out.println();

        // Tablero de sudoku resoluble para usar el algoritmo que los resuelve.
        int[][] tablero_a_probar ={
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
        if (resolverSudoku(tablero_a_probar)) {
            System.out.println("Sudoku completado:");
            mostrarTablero(tablero_a_probar);
        } else {
            System.out.println("No tiene solución el sudoku introducido.");
        }
    }
    }
