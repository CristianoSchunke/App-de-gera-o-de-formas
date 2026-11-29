import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import javax.swing.JPanel;

public class PainelDesenho extends JPanel {

    // tamanho usado num clique simples (sem arrastar) e nas formas aleatórias
    private static final int TAMANHO_PADRAO = 60;
    // arrastos menores que isso contam como clique simples
    private static final int ARRASTO_MINIMO = 5;

    private ArrayList<Forma> formas = new ArrayList<>();
    private Random random = new Random();

    private TipoForma tipoSelecionado = TipoForma.CIRCULO;
    private Color corSelecionada = Color.BLUE;

    // forma que aparece enquanto o usuário arrasta o mouse (ainda não foi adicionada)
    private Forma formaPrevia;

    public PainelDesenho() {
        setBackground(Color.WHITE);

        ArrastoDoMouse arrasto = new ArrastoDoMouse();
        addMouseListener(arrasto);
        addMouseMotionListener(arrasto);
    }

    public void setTipoSelecionado(TipoForma tipo) {
        this.tipoSelecionado = tipo;
    }

    public Color getCorSelecionada() {
        return corSelecionada;
    }

    public void setCorSelecionada(Color cor) {
        this.corSelecionada = cor;
    }

    public void addForma(Forma forma) {
        formas.add(forma);
        // da maior para a menor área: as grandes são desenhadas primeiro
        // e as pequenas ficam por cima, sem serem escondidas
        Collections.sort(formas, Collections.reverseOrder());
        repaint();
    }

    /** Cria uma forma do tipo e da cor selecionados num lugar aleatório da tela. */
    public void addFormaAleatoria() {
        int tamanho = 40 + random.nextInt(81);   // entre 40 e 120 pixels
        Forma forma = tipoSelecionado.criar(0, 0, tamanho);
        forma.setCor(corSelecionada);
        sortearPosicao(forma);
        addForma(forma);
    }

    public void limpar() {
        formas.clear();
        repaint();
    }

    private void sortearPosicao(Forma forma) {
        // Math.max evita erro se a janela for menor que a forma
        int maxX = Math.max(1, getWidth() - forma.getTamanho());
        int maxY = Math.max(1, getHeight() - forma.getTamanho());
        forma.setX(random.nextInt(maxX));
        forma.setY(random.nextInt(maxY));
    }

    /** Monta a forma que vai do ponto onde o mouse foi apertado até o ponto atual. */
    private Forma criarFormaArrastada(Point inicio, Point fim) {
        int dx = fim.x - inicio.x;
        int dy = fim.y - inicio.y;
        int tamanho = Math.max(Math.abs(dx), Math.abs(dy));

        // a forma cresce para o lado em que o mouse foi arrastado
        int x = (dx >= 0) ? inicio.x : inicio.x - tamanho;
        int y = (dy >= 0) ? inicio.y : inicio.y - tamanho;

        Forma forma = tipoSelecionado.criar(x, y, tamanho);
        forma.setCor(corSelecionada);
        return forma;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);    // limpa o fundo

        // deixa as bordas das formas suaves
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Forma forma : formas) {
            forma.desenhar(g2);     // polimorfismo: cada forma sabe se desenhar
        }

        if (formaPrevia != null) {
            formaPrevia.desenhar(g2);
        }
    }

    /**
     * Trata o mouse sobre o painel:
     * - apertar e arrastar: define onde a forma começa e o tamanho dela;
     * - só clicar: cria uma forma de tamanho padrão centralizada no clique.
     */
    private class ArrastoDoMouse extends MouseAdapter {

        private Point inicio;

        @Override
        public void mousePressed(MouseEvent e) {
            inicio = e.getPoint();
        }

        @Override
        public void mouseDragged(MouseEvent e) {
            if (inicio == null) {
                return;
            }
            formaPrevia = criarFormaArrastada(inicio, e.getPoint());
            // a prévia fica meio transparente para diferenciar das formas prontas
            Color cor = corSelecionada;
            formaPrevia.setCor(new Color(cor.getRed(), cor.getGreen(), cor.getBlue(), 120));
            repaint();
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            if (inicio == null) {
                return;
            }

            Forma forma = criarFormaArrastada(inicio, e.getPoint());
            if (forma.getTamanho() < ARRASTO_MINIMO) {
                // foi só um clique: forma de tamanho padrão com o centro no clique
                int meio = TAMANHO_PADRAO / 2;
                forma = tipoSelecionado.criar(inicio.x - meio, inicio.y - meio, TAMANHO_PADRAO);
                forma.setCor(corSelecionada);
            }

            formaPrevia = null;
            inicio = null;
            addForma(forma);
        }
    }
}
