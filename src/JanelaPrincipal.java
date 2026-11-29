import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

public class JanelaPrincipal extends JFrame {

    private PainelDesenho painel = new PainelDesenho();
    private JButton botaoCor = new JButton("COR");

    public JanelaPrincipal() {
        super("Gerador de Formas");
        setSize(600, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);   // abre centralizada

        JPanel barraBotoes = new JPanel();   // FlowLayout: botões lado a lado e centralizados

        // um botão para cada tipo de forma; o ButtonGroup deixa só um marcado por vez
        ButtonGroup grupoFormas = new ButtonGroup();
        for (TipoForma tipo : TipoForma.values()) {
            JToggleButton botao = new JToggleButton(tipo.getNome());
            botao.addActionListener(e -> {
                painel.setTipoSelecionado(tipo);
                painel.addFormaAleatoria();
            });
            grupoFormas.add(botao);
            barraBotoes.add(botao);

            if (tipo == TipoForma.CIRCULO) {
                botao.setSelected(true);   // começa com o círculo escolhido
            }
        }

        botaoCor.addActionListener(e -> escolherCor());
        atualizarIconeCor();
        barraBotoes.add(botaoCor);

        JButton botaoLimpar = new JButton("LIMPAR");
        botaoLimpar.addActionListener(e -> painel.limpar());
        barraBotoes.add(botaoLimpar);

        JLabel dica = new JLabel("Clique ou arraste na tela para desenhar a forma escolhida",
                JLabel.CENTER);

        add(dica, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);
        add(barraBotoes, BorderLayout.SOUTH);
    }

    /** Abre uma janelinha com as cores primárias para o usuário escolher uma. */
    private void escolherCor() {
        String[] nomes = {"Vermelho", "Amarelo", "Azul"};
        Color[] cores = {Color.RED, Color.YELLOW, Color.BLUE};

        int escolha = JOptionPane.showOptionDialog(this, "Escolha a cor das formas:", "Cor",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, nomes, null);

        if (escolha >= 0) {   // -1 quando o usuário fecha a janelinha sem escolher
            painel.setCorSelecionada(cores[escolha]);
            atualizarIconeCor();
        }
    }

    /** Mostra no botão COR um quadradinho com a cor atual. */
    private void atualizarIconeCor() {
        BufferedImage imagem = new BufferedImage(14, 14, BufferedImage.TYPE_INT_RGB);
        Graphics g = imagem.getGraphics();
        g.setColor(painel.getCorSelecionada());
        g.fillRect(0, 0, 14, 14);
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, 13, 13);
        g.dispose();
        botaoCor.setIcon(new ImageIcon(imagem));
    }
}
