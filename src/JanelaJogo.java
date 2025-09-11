import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class JanelaJogo extends JFrame {

    public JanelaJogo() {
        super("Jogo da Coleta Seletiva");

        TelaJogo tela = new TelaJogo();
        
        this.getContentPane().add(tela);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack(); 
        this.setLocationRelativeTo(null); 
        
        this.setVisible(true); 

        tela.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new JanelaJogo();
            }
        });
    }
}
