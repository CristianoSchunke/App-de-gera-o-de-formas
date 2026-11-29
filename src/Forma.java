
import java.awt.Graphics;

public abstract class Forma implements Comparable<Forma> {

    protected int x;
    protected int y;

    public Forma(int x, int y) {
        this.x = x;
        this.y = y;
    }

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

    // métodos
    public abstract double calcularArea();

    public abstract int getTamanho();

    public abstract void desenhar(Graphics g);

    @Override
    public int compareTo(Forma outraForma) {
        return Double.compare(this.calcularArea(), outraForma.calcularArea());
    }

}
