// Arquivo: Lixo.java
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Lixo {

    public enum Tipo { PAPEL, PLASTICO, VIDRO, METAL }

    public int x, y, velocidade;
    public Image imagem;
    public Tipo tipo;

    public Lixo(int x, int y, int velocidade, Tipo tipo) {
        this.x = x;
        this.y = y;
        this.velocidade = velocidade;
        this.tipo = tipo;

        try {
            switch (tipo) {
                case PAPEL:    imagem = ImageIO.read(new File("res/lixo_papel.png")); break;
                case PLASTICO: imagem = ImageIO.read(new File("res/lixo_plastico.png")); break;
                case VIDRO:    imagem = ImageIO.read(new File("res/lixo_vidro.png")); break;
                case METAL:    imagem = ImageIO.read(new File("res/lixo_metal.png")); break;
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar imagem do lixo: " + e.getMessage());
        }
    }

    public void mover() {
        this.y += this.velocidade;
    }

    public void desenhar(Graphics g) {
        g.drawImage(imagem, x, y, 50, 50, null); // Desenha a imagem com tamanho 50x50
    }

    public void grudarNoJogador(Jogador jogador) {
        this.x = jogador.x + (jogador.largura / 2) - 25; // 25 é metade do tamanho do lixo
        this.y = jogador.y - 50; // 50 é o tamanho do lixo
    }
}