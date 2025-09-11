import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Jogador {
    public int x, y, largura, altura, velocidade;
    public boolean carregandoLixo;
    public Lixo lixoCarregado;
    private Image imagem;

    public Jogador() {
        this.largura = 120; 
        this.altura = 80;   
        this.x = (800 - this.largura) / 2; 
        this.y = 450;
        this.velocidade = 15;
        this.carregandoLixo = false;
        this.lixoCarregado = null;

        try {
            imagem = ImageIO.read(new File("res/cesta.png"));
        } catch (IOException e) {
            System.out.println("Erro ao carregar imagem do jogador: " + e.getMessage());
        }
    }
    
    public void resetar() {
        this.x = (800 - this.largura) / 2; 
        this.carregandoLixo = false;      
        this.lixoCarregado = null;
    }

    public void desenhar(Graphics g) {
        g.drawImage(imagem, x, y, largura, altura, null);
    }

    public void moverParaEsquerda() { x -= velocidade; }
    public void moverParaDireita() { x += velocidade; }
    public void pegarLixo(Lixo lixo) {
        this.lixoCarregado = lixo;
        this.carregandoLixo = true;
    }
    public void soltarLixo() {
        this.lixoCarregado = null;
        this.carregandoLixo = false;
    }
}
