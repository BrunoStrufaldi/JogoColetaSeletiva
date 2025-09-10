    // Arquivo: TelaJogo.java
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class TelaJogo extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(new Color(230, 230, 230));

        // Desenhando a lixeira azul
        g.setColor(Color.BLUE);
        g.fillRect(100, 450, 80, 100);
    }
}

