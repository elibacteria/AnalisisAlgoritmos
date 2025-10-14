package tarea5bdaa;

import java.util.ArrayList;
import java.util.List;

public class AlanTuring {
    
    public static List<String[]> decodificador(String mensajeCifrado, String alfabeto){
        List<String[]> resultados = new ArrayList<>();
        int n = alfabeto.length();
        
        for(int desplazamiento = 0; desplazamiento < n; desplazamiento++){
            StringBuilder mensajeDescifrado = new StringBuilder();
            
            for(char c : mensajeCifrado.toCharArray()){
                int posicionActual = alfabeto.indexOf(c);
                
                if(posicionActual != -1){
                    int posicionNueva = (posicionActual - desplazamiento + n) % n;
                    mensajeDescifrado.append(alfabeto.charAt(posicionNueva));
                } else{
                    mensajeDescifrado.append(c);
                }
            }
            
            resultados.add(new String[]{
                String.valueOf(desplazamiento),
                mensajeDescifrado.toString()
            });
        }
        return resultados;
    }
}
