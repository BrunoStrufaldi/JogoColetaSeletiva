// Arquivo: JanelaJogo.java (Versão Final e Corrigida)

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class JanelaJogo extends JFrame {

    public JanelaJogo() {
        super("Jogo da Coleta Seletiva");

        // Cria o painel do jogo
        TelaJogo tela = new TelaJogo();
        
        // Adiciona o painel à janela
        this.getContentPane().add(tela);

        // Configurações padrão da janela
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack(); // Ajusta o tamanho da janela ao do painel
        this.setLocationRelativeTo(null); // Centraliza
        
        // Torna a janela visível PRIMEIRO
        this.setVisible(true); 

        // AGORA, com a janela já visível, pede o foco para o painel.
        // Esta é a linha que fez o teste funcionar.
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