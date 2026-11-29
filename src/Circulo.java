
import java.awt.Graphics;

public class Circulo extends Forma {

    private int raio;

    public Circulo(int x, int y, int raio) {
        super(x, y);
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;

    }

    @Override
    public int getTamanho() {
        return raio * 2;
    }

    @Override
    public void desenhar(Graphics g) {
        g.drawOval(x, y, getTamanho(), getTamanho());
    }

}
