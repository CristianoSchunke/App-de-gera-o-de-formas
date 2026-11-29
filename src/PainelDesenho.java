
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JPanel;

public class PainelDesenho extends JPanel {

    private ArrayList<Forma> formas = new ArrayList<>();

    public void addForma(Forma forma) {
        formas.add(forma);
        Collections.sort(formas);
        repaint();

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Forma f : formas) {
            f.desenhar(g);
        }
    }

}
