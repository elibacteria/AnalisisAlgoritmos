package problemauno;

import java.util.ArrayList;

public class ProblemaUno {
    static int n = 7;
    static int m = 10;
    
    public static void main(String[] args) {
        System.out.println("Tablero: " + n + " x " + m);
        System.out.println("Inicia en: (0, 0)");
        System.out.println("Termina en: (" + (n-1) + ", " + (m-1) + ")");
        
        //Para determinar si existe un camino
        System.out.println("Existe un camino?");
        boolean[][] visitado = new boolean[n][m];
        boolean existe = existeCamino(0, 0, visitado);
        System.out.println(existe);
        
        //Para determinar todos los caminos posibles
        visitado = new boolean[n][m];
        ArrayList<ArrayList<String>> caminosPosibles = new ArrayList<>();
        ArrayList<String> caminoActual = new ArrayList<>();
        
        encontrarCaminosPosibles(0, 0, visitado, caminoActual, caminosPosibles);
        
        System.out.println("Numero de caminos encontrados: " + caminosPosibles.size());
        
        //Para mostrar los caminos
        for (int i = 0; i < caminosPosibles.size(); i++) {
            System.out.println("\nCamino " + (i+1) + ":");
            System.out.println(String.join(" -> ", caminosPosibles.get(i))); 
        }
    }
    
    public static boolean existeCamino(int row, int col, boolean[][] visitado){
        if(row == n-1 && col == m-1){
            return true;
        }
        
        if(row < 0 || row >= n || col < 0 || col >= m){
            return false;
        }
        
        if(visitado[row][col]){
            return false;
        }
        
        visitado[row][col] = true;
        
        boolean derecha = existeCamino(row, col + 3, visitado);
        boolean abajo = existeCamino(row + 2, col, visitado);
        
        visitado[row][col] = false;
        
        return derecha || abajo;
    }
    
    public static void encontrarCaminosPosibles(int row, int col, boolean[][] visitado, ArrayList<String> caminoActual, ArrayList<ArrayList<String>> caminosPosibles){
        
        if (row < 0 || row >= n || col < 0 || col >= m){
            return;
        }
        
        if(visitado[row][col]){
            return;
        }
        
        visitado[row][col] = true;
        caminoActual.add("(" + row + "," + col + ")");
        
        if (row == n-1 && col == m-1) {
            caminosPosibles.add(new ArrayList<>(caminoActual));
            visitado[row][col] = false;
            caminoActual.remove(caminoActual.size() - 1);
            return;
        }
        
        encontrarCaminosPosibles(row, col + 3, visitado, caminoActual, caminosPosibles);
       
        encontrarCaminosPosibles(row + 2, col, visitado, caminoActual, caminosPosibles);
        
        visitado[row][col] = false;
        caminoActual.remove(caminoActual.size() - 1);
    }
    
}
