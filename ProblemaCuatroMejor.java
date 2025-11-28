package problemacuatromejor;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ProblemaCuatroMejor {

    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Poste> postes = new ArrayList<>();
        
        try{
            Scanner sc = new Scanner(new File("src/problemacuatromejor/campo.in"));
            
            while(sc.hasNext()){
                int x = sc.nextInt();
                int y = sc.nextInt();
                
                if(x == -1 && y == -1){
                    break;
                }
                Poste nuevoPoste = new Poste(x, y);
                postes.add(nuevoPoste);
            }
            sc.close();
            
        } catch(FileNotFoundException e){
            System.out.println("No se encontro el archivo");
            return;
        }
        
        ArrayList<Poste> hull = convexHull(postes);
        System.out.println("Postes totales: " + postes.size());
        System.out.println("Postes calculados en hull: " + hull.size());
        
        Terreno mayorTerreno = encontrarArea(hull);
        
        PrintWriter writer = new PrintWriter("campo.out");
        writer.println(mayorTerreno.getP1().getX() + " " + mayorTerreno.getP1().getY());
        writer.println(mayorTerreno.getP2().getX() + " " + mayorTerreno.getP2().getY());
        writer.println(mayorTerreno.getP3().getX() + " " + mayorTerreno.getP3().getY());
        
        writer.close();
        System.out.println("El resultado se encuentra en el archivo campo.out");  
    }
    
    public static long cruzado(Poste a, Poste b, Poste c){
        return (long)(b.getX() - a.getX()) * (c.getY() - a.getY()) - 
           (long)(b.getY() - a.getY()) * (c.getX() - a.getX());
    }
    
    public static ArrayList<Poste> convexHull(ArrayList<Poste> postes) {
        // Para ordenar duplicados
        ArrayList<Poste> points = new ArrayList<>(postes);
        Collections.sort(points);
    
        // Quitar duplicados
        ArrayList<Poste> uniquePoints = new ArrayList<>();
        for (Poste p : points) {
            if (uniquePoints.isEmpty() || !uniquePoints.get(uniquePoints.size()-1).equals(p)) {
                uniquePoints.add(p);
            }
        }
        
        if (uniquePoints.size() <= 1) {
            return uniquePoints;
        }
    
        // Lower hull
        ArrayList<Poste> lower = new ArrayList<>();
        for (Poste p : uniquePoints) {
            while (lower.size() >= 2 && cruzado(lower.get(lower.size()-2), lower.get(lower.size()-1), p) <= 0) {
                lower.remove(lower.size()-1);
            }
            lower.add(p);
        }
    
        // Upper hull
        ArrayList<Poste> upper = new ArrayList<>();
        for (int i = uniquePoints.size()-1; i >= 0; i--) {
            Poste p = uniquePoints.get(i);
            while (upper.size() >= 2 && cruzado(upper.get(upper.size()-2), upper.get(upper.size()-1), p) <= 0) {
                
                upper.remove(upper.size()-1);
            }
            upper.add(p);
        }
    
        // Quitar ultimos duplicados
        lower.remove(lower.size()-1);
        upper.remove(upper.size()-1);
        lower.addAll(upper);
    
        return lower;
    }
    
    public static Terreno encontrarArea(ArrayList<Poste> postes){
        int n = postes.size();
        double areaMax = 0;
        Terreno mayorTerreno = null;
        int count = 0;
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for(int k = j + 1; k < n; k++){
                    Poste p1 = postes.get(i);
                    Poste p2 = postes.get(j);
                    Poste p3 = postes.get(k);
                    count++;
                    
                    Terreno t = new Terreno(p1, p2, p3);
                    double area = t.calcularArea();
                    
                    if(area > areaMax){
                        areaMax = area;
                        mayorTerreno = t;
                    }        
                }   
            }   
        }
        System.out.println("Combinaciones probadas: " + count);
        return mayorTerreno;
    }
}
