package tarea5bdaa;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import static tarea5bdaa.AlanTuring.decodificador;

public class Tarea5bDAA {

    public static void main(String[] args) {
        
        String alfabeto = "abcdefghijklmnñopqrstuvwxyz ,.";
        
        try{
            String mensajeCifrado = new String(
            Files.readAllBytes(Paths.get("secreto.txt"))
            ).trim();
            
            List<String[]> resultados = decodificador(mensajeCifrado, alfabeto);
            
            System.out.println("El codigo descifrado es: ");
            for(String[] resultado : resultados){
                int desplazamiento = Integer.parseInt(resultado[0]);
                String mensaje = resultado[1];
                System.out.printf("Desplazamiento %2d: %s%n", desplazamiento, mensaje);
                System.out.println("-".repeat(80));
            }
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
