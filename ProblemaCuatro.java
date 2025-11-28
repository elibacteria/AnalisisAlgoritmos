package problemacuatro;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class ProblemaCuatro {
    
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Poste> postes = new ArrayList<>();
        
        try{
            Scanner sc = new Scanner(new File("src/problemacuatro/campo.in"));
            
            while(sc.hasNext()){
                int x = sc.nextInt();
                int y = sc.nextInt();
                
                if(x == -1 && y == -1){
                    break;
                }
                //System.out.println("Leido: (" + x + ", " + y + ")");
                
                Poste nuevoPoste = new Poste(x, y);
                postes.add(nuevoPoste);
            }
            
            sc.close();
            
        } catch(FileNotFoundException e){
            System.out.println("No se encontro el archivo");
            return;
        }
        
        float areaMaxima = 0;
        Terreno mayorTerreno = null;
        int count = 0;
        
        for(int i = 0; i < postes.size(); i++) {
            for (int j = i + 1; j < postes.size(); j++) {
                for (int k = j + 1; k < postes.size(); k++) {
                    
                    Terreno t = new Terreno(postes.get(i), postes.get(j), postes.get(k));
                    count++;
                    
                    float area = t.calcularArea();
                    
                    if(area > areaMaxima){
                        areaMaxima = area;
                        mayorTerreno = t;
                    }
                }  
            }
        }
        System.out.println("Combinaciones probadas: " + count);
        
        PrintWriter writer = new PrintWriter("campo.out");
        
        writer.println(mayorTerreno.getP1().getX() + " " + mayorTerreno.getP1().getY());
        writer.println(mayorTerreno.getP2().getX() + " " + mayorTerreno.getP2().getY());
        writer.println(mayorTerreno.getP3().getX() + " " + mayorTerreno.getP3().getY());
        
        writer.close();
        System.out.println("El resultado se encuentra en el archivo campo.out");
    }   
}