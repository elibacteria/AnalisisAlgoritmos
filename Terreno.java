package problemacuatromejor;

public class Terreno {
    //Variables de cada vertice (poste 1, 2 y 3)
    private Poste p1, p2, p3;

    //Metodo para calcular el área. Fórmula de Area = |x1(y2-y3) + x2(y3 - y1) + x3(y1 - y2)|/2
    public float calcularArea(){
        return (float) Math.abs(p1.getX() * (p2.getY() - p3.getY()) + p2.getX() * (p3.getY() - p1.getY()) + p3.getX() * (p1.getY() - p2.getY())) / 2.0f;
    }

    public Terreno(Poste p1, Poste p2, Poste p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public Poste getP1() {
        return p1;
    }

    public void setP1(Poste p1) {
        this.p1 = p1;
    }

    public Poste getP2() {
        return p2;
    }

    public void setP2(Poste p2) {
        this.p2 = p2;
    }

    public Poste getP3() {
        return p3;
    }

    public void setP3(Poste p3) {
        this.p3 = p3;
    }

    @Override
    public String toString() {
        return "Terreno{" + "p1=" + p1 + ", p2=" + p2 + ", p3=" + p3 + '}';
    }
    
}
