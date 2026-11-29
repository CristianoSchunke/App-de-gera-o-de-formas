import java.awt.Color;
import java.awt.Graphics;

public class Triangulo extends Forma {

    private int lado;

    public Triangulo(int x, int y, int lado) {
        super(x, y);
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        double altura = lado * Math.sqrt(3) / 2;
        return lado * altura / 2;
    }

    @Override
    public int getTamanho() {
        return lado;
    }

    @Override
    public void desenhar(Graphics g) {
        int altura = (int) (lado * Math.sqrt(3) / 2);
        int[] pontosX = {x + lado / 2, x, x + lado};
        int[] pontosY = {y, y + altura, y + altura};

        g.setColor(cor);
        g.fillPolygon(pontosX, pontosY, 3);
        g.setColor(Color.BLACK);
        g.drawPolygon(pontosX, pontosY, 3);
    }

}
