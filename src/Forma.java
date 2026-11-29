
import java.awt.Color;
import java.awt.Graphics;

public abstract class Forma implements Comparable<Forma> {

    protected int x;
    protected int y;
    protected Color cor;

    public Forma(int x, int y) {
        this.x = x;
        this.y = y;
        this.cor = Color.BLACK;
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

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor){
        this.cor = cor;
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
