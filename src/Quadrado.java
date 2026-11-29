import java.awt.Graphics;
public class Quadrado extends Forma  {
    private int lado;

    public Quadrado(int x, int y, int lado) {
        super(x, y);
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado*lado;

    }

    @Override
    public int getTamanho() {
        return lado;
    }

    @Override
    public void desenhar(Graphics g) {
        g.drawRect(x, y, getTamanho(), getTamanho());
    }

}

