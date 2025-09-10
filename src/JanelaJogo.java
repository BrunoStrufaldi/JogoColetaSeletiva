 // Arquivo: JanelaJogo.java
import javax.swing.JFrame;

public class JanelaJogo extends JFrame {
    public JanelaJogo() {
        TelaJogo tela = new TelaJogo();
        add(tela);

        setTitle("Jogo da Coleta Seletiva");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        JanelaJogo janela = new JanelaJogo();
        janela.setVisible(true);
    }
}

