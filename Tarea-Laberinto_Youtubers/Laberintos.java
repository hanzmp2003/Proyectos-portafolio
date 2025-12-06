public class Laberintos {
    // Mapas
    String[][] mapaA = { 
        {"I","-","-","X","-","-","S"}, 
        {"X","-","X","X","X","-","-"}, 
        {"-","-","S","-","X","X","-"}, 
        {"-","-","X","-","-","-","-"}, 
        {"X","X","-","-","-","S","-"} 
    };
    String[][] mapaB = { 
        {"X","-","-","X","-","-","S"}, 
        {"-","X","X","-","X","X","-"}, 
        {"-","I","-","-","-","X","-"}, 
        {"X","X","X","-","X","X","-"}, 
        {"-","S","-","-","-","-","-"}, 
        {"-","X","X","X","-","X","X"}, 
        {"S","-","-","-","-","-","X"} 
    };
    String[][] mapaC = { 
        {"I","-","-","-","X","X","-","-","-","S"}, 
        {"X","-","X","X","-","-","X","X","-","-"}, 
        {"-","-","S","-","-","-","X","-","-","X"}, 
        {"X","X","-","X","X","-","X","X","-","-"}, 
        {"-","-","X","-","-","-","-","-","X","-"}, 
        {"S","-","-","X","X","-","X","X","-","-"}, 
        {"-","-","X","-","-","-","-","X","-","S"}, 
        {"X","X","-","-","-","X","-","-","-","-"} 
    };
    String[][] mapaD = { 
        {"I","-","-","-","-","X","X","-","-","-","-","S"}, 
        {"X","X","-","X","X","-","-","X","X","-","X","X"}, 
        {"-","-","S","-","-","-","-","-","X","-","-","-"}, 
        {"X","X","-","X","X","X","X","-","X","X","-","-"}, 
        {"-","-","X","-","-","-","-","-","X","-","-","S"}, 
        {"S","-","-","-","X","X","-","-","-","X","-","-"} 
    };

    // Movimientos y letras WASD
    int[][] movimientos = {
        {-1, 0}, // W - arriba
        {1, 0},  // S - abajo
        {0, -1}, // A - izquierda
        {0, 1}   // D - derecha
    };
    char[] letrasMovimientos = {'W', 'S', 'A', 'D'};

    int startX = -1;
    int startY = -1;

    // Encontrar la posición inicial "I"
    public void encontrarInicio(String[][] mapa){
        for(int i = 0; i < mapa.length; i++){
            for(int j = 0; j < mapa[0].length; j++){
                if(mapa[i][j].equals("I")){
                    startX = i;
                    startY = j;
                    return; // se detiene al encontrar la primera "I"
                }
            }
        }
    }

    // Método recursivo de backtracking con ruta WASD
    private boolean backtrack(String[][] mapa, boolean[][] visitado, int x, int y, char[] ruta, int indice){
        if(mapa[x][y].equals("S")){
            // Imprimir la ruta encontrada
            for(int i = 0; i < indice; i++){
                System.out.print(ruta[i]);
            }
            System.out.println();
            return true;
        }

        visitado[x][y] = true;

        for(int i = 0; i < movimientos.length; i++){
            int nx = x + movimientos[i][0];
            int ny = y + movimientos[i][1];

            if(nx >= 0 && nx < mapa.length && ny >= 0 && ny < mapa[0].length && !mapa[nx][ny].equals("X") && !visitado[nx][ny]) {

                ruta[indice] = letrasMovimientos[i]; // guardamos el movimiento
                if(backtrack(mapa, visitado, nx, ny, ruta, indice + 1)){
                    return true; // detener al encontrar la meta
                }
                // no hace falta eliminar, se sobrescribirá en la próxima llamada
            }
        }

        visitado[x][y] = false;
        return false;
    }

    // Método principal para recorrer el laberinto
    public void recorrerLaberintoBacktracking(String[][] mapa){
        encontrarInicio(mapa);

        if(startX == -1 || startY == -1){
            System.out.println("No se encontró el inicio");
            return;
        }

        int maxPasos = mapa.length * mapa[0].length;
        char[] ruta = new char[maxPasos];
        boolean[][] visitado = new boolean[mapa.length][mapa[0].length];

        if(!backtrack(mapa, visitado, startX, startY, ruta, 0)){
            System.out.println("No se encontró un camino a la meta");
        }
    }
}