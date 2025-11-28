package problemacuatromejor;

public class Poste implements Comparable<Poste> {
    //Variables de coordenadas
    private int x;
    private int y;

    //Constructor sobrecargado
    public Poste(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //Gets y sets
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public int compareTo(Poste otro) {
        if(this.x != otro.x){
            return Integer.compare(this.x, otro.x);
        }
        return Integer.compare(this.y, otro.y);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Poste)) return false;
        Poste p = (Poste) obj;
        return this.x == p.x && this.y == p.y;
    }
    
    @Override
    public int hashCode(){
        return x * 1000 + y;
    }
}