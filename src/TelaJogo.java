// Arquivo: TelaJogo.java (com imagens das lixeiras e textos centralizados)

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;

public class TelaJogo extends JPanel implements ActionListener {

    private enum Estado { MENU, JOGANDO, FIM_DE_JOGO }
    private Estado estadoAtual;

    private Image fundo;
    private Lixo lixoAtual;
    private Jogador jogador;
    private Timer gameLoop;
    private int pontuacao, vidas;
    private Random random;

    private boolean telaTremendo = false;
    private int duracaoTremor = 0;
    private final int INTENSIDADE_TREMOR = 10;

    // --- NOVAS VARIÁVEIS PARA AS IMAGENS DAS LIXEIRAS ---
    private Image imgLixeiraAzul;
    private Image imgLixeiraVermelha;
    private Image imgLixeiraVerde;
    private Image imgLixeiraAmarela;

    // Retângulos para a lógica de colisão (mantemos como referência de área)
    private Rectangle lixeiraAzul = new Rectangle(80, 450, 100, 120);
    private Rectangle lixeiraVermelha = new Rectangle(260, 450, 100, 120);
    private Rectangle lixeiraVerde = new Rectangle(440, 450, 100, 120);
    private Rectangle lixeiraAmarela = new Rectangle(620, 450, 100, 120);

    public TelaJogo() {
        this.setPreferredSize(new Dimension(800, 600));
        random = new Random();
        
        // --- CARREGAMENTO DAS IMAGENS DO FUNDO E DAS LIXEIRAS ---
        try {
            fundo = ImageIO.read(new File("res/fundo.png"));
            imgLixeiraAzul = ImageIO.read(new File("res/lixeira_azul.png"));
            imgLixeiraVermelha = ImageIO.read(new File("res/lixeira_vermelha.png"));
            imgLixeiraVerde = ImageIO.read(new File("res/lixeira_verde.png"));
            imgLixeiraAmarela = ImageIO.read(new File("res/lixeira_amarela.png"));
        } catch (IOException e) { 
            System.err.println("Erro ao carregar imagem: " + e.getMessage());
            e.printStackTrace(); 
            // Uma imagem de placeholder pode ser útil aqui se alguma falhar
        }

        jogador = new Jogador();
        estadoAtual = Estado.MENU;
        
        configurarTeclas();

        gameLoop = new Timer(16, this);
        gameLoop.start();
    }
    
    private void iniciarTremor() {
        telaTremendo = true;
        duracaoTremor = 15;
    }

    private void configurarTeclas() {
        InputMap inputMap = this.getInputMap(JPanel.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        ActionMap actionMap = this.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("ENTER"), "enterAction");
        actionMap.put("enterAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (estadoAtual == Estado.MENU) {
                    iniciarJogo();
                } else if (estadoAtual == Estado.FIM_DE_JOGO) {
                    estadoAtual = Estado.MENU;
                }
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("SPACE"), "spaceAction");
        actionMap.put("spaceAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (estadoAtual == Estado.JOGANDO) {
                    tentarSoltarLixo();
                }
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("LEFT"), "leftAction");
        actionMap.put("leftAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (estadoAtual == Estado.JOGANDO) {
                    jogador.moverParaEsquerda();
                }
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("RIGHT"), "rightAction");
        actionMap.put("rightAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (estadoAtual == Estado.JOGANDO) {
                    jogador.moverParaDireita();
                }
            }
        });
    }

    private void iniciarJogo() {
        pontuacao = 0;
        vidas = 3;
        jogador.resetar();
        gerarNovoLixo();
        estadoAtual = Estado.JOGANDO;
    }

    private void gerarNovoLixo() {
        int tipoLixo = random.nextInt(4);
        Lixo.Tipo tipo = Lixo.Tipo.values()[tipoLixo];
        int x = random.nextInt(750);
        lixoAtual = new Lixo(x, -50, 3, tipo);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g.create();

        if (telaTremendo) {
            int tremorX = random.nextInt(INTENSIDADE_TREMOR * 2) - INTENSIDADE_TREMOR;
            int tremorY = random.nextInt(INTENSIDADE_TREMOR * 2) - INTENSIDADE_TREMOR;
            g2d.translate(tremorX, tremorY);
        }

        g2d.drawImage(fundo, 0, 0, this);
        if (estadoAtual == Estado.JOGANDO) {
            desenharLixeirasETextos(g2d);
        }
        
        g2d.dispose();

        if (estadoAtual == Estado.MENU) {
            desenharMenu(g);
        } else if (estadoAtual == Estado.FIM_DE_JOGO) {
            desenharFimDeJogo(g);
        }
    }
    
    // --- MÉTODO REVISADO PARA DESENHAR IMAGENS E TEXTOS CENTRALIZADOS ---
    private void desenharLixeirasETextos(Graphics g) {
        // Desenha as imagens das lixeiras
        if (imgLixeiraAzul != null) g.drawImage(imgLixeiraAzul, lixeiraAzul.x, lixeiraAzul.y, lixeiraAzul.width, lixeiraAzul.height, null);
        if (imgLixeiraVermelha != null) g.drawImage(imgLixeiraVermelha, lixeiraVermelha.x, lixeiraVermelha.y, lixeiraVermelha.width, lixeiraVermelha.height, null);
        if (imgLixeiraVerde != null) g.drawImage(imgLixeiraVerde, lixeiraVerde.x, lixeiraVerde.y, lixeiraVerde.width, lixeiraVerde.height, null);
        if (imgLixeiraAmarela != null) g.drawImage(imgLixeiraAmarela, lixeiraAmarela.x, lixeiraAmarela.y, lixeiraAmarela.width, lixeiraAmarela.height, null);
        
        // Desenha os nomes das lixeiras centralizados na imagem
        g.setColor(Color.WHITE);
        Font fontNomesLixeiras = new Font("Arial", Font.BOLD, 14); // Fonte ligeiramente menor para caber
        g.setFont(fontNomesLixeiras);
        FontMetrics fm = g.getFontMetrics(fontNomesLixeiras);

        // PAPEL
        String textoPapel = "PAPEL";
        int larguraPapel = fm.stringWidth(textoPapel);
        g.drawString(textoPapel, lixeiraAzul.x + (lixeiraAzul.width - larguraPapel) / 2, lixeiraAzul.y + lixeiraAzul.height / 2 + fm.getAscent() / 2);

        // PLÁSTICO
        String textoPlastico = "PLÁSTICO";
        int larguraPlastico = fm.stringWidth(textoPlastico);
        g.drawString(textoPlastico, lixeiraVermelha.x + (lixeiraVermelha.width - larguraPlastico) / 2, lixeiraVermelha.y + lixeiraVermelha.height / 2 + fm.getAscent() / 2);
        
        // VIDRO
        String textoVidro = "VIDRO";
        int larguraVidro = fm.stringWidth(textoVidro);
        g.drawString(textoVidro, lixeiraVerde.x + (lixeiraVerde.width - larguraVidro) / 2, lixeiraVerde.y + lixeiraVerde.height / 2 + fm.getAscent() / 2);

        // METAL
        String textoMetal = "METAL";
        int larguraMetal = fm.stringWidth(textoMetal);
        g.drawString(textoMetal, lixeiraAmarela.x + (lixeiraAmarela.width - larguraMetal) / 2, lixeiraAmarela.y + lixeiraAmarela.height / 2 + fm.getAscent() / 2);


        jogador.desenhar(g);
        lixoAtual.desenhar(g);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Pontos: " + pontuacao, 20, 30);
        g.drawString("Vidas: " + vidas, getWidth() - 120, 30);
    }

    private void desenharMenu(Graphics g) {
        Font fonteTitulo = new Font("Arial", Font.BOLD, 50);
        g.setFont(fonteTitulo);
        
        FontMetrics fm = g.getFontMetrics();
        String textoTitulo = "Jogo da Coleta Seletiva";
        int larguraTitulo = fm.stringWidth(textoTitulo);
        
        int xTitulo = (getWidth() - larguraTitulo) / 2;
        int yTitulo = 200;

        g.setColor(Color.BLACK);
        g.drawString(textoTitulo, xTitulo + 3, yTitulo + 3);

        g.setColor(Color.WHITE);
        g.drawString(textoTitulo, xTitulo, yTitulo);
        
        Font fonteSubtitulo = new Font("Arial", Font.PLAIN, 24);
        g.setFont(fonteSubtitulo);
        fm = g.getFontMetrics();
        String textoSubtitulo = "Pressione ENTER para começar";
        int larguraSubtitulo = fm.stringWidth(textoSubtitulo);
        int xSubtitulo = (getWidth() - larguraSubtitulo) / 2;

        g.setColor(Color.BLACK);
        g.drawString(textoSubtitulo, xSubtitulo + 2, 302);
        g.setColor(Color.WHITE);
        g.drawString(textoSubtitulo, xSubtitulo, 300);
    }

    private void desenharFimDeJogo(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("FIM DE JOGO", 250, 200);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 24));
        g.drawString("Sua pontuação final: " + pontuacao, 260, 250);
        g.drawString("Pressione ENTER para voltar ao menu", 190, 350);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (telaTremendo) {
            duracaoTremor--;
            if (duracaoTremor <= 0) {
                telaTremendo = false;
            }
        }

        if (estadoAtual == Estado.JOGANDO) {
            atualizarJogando();
        }
        repaint();
    }
    
    private void atualizarJogando() {
        if (jogador.carregandoLixo) {
            lixoAtual.grudarNoJogador(jogador);
        } else {
            lixoAtual.mover();
        }
        
        if (lixoAtual.y > getHeight()) {
            vidas--;
            verificarFimDeJogo();
            if(estadoAtual == Estado.JOGANDO) {
                gerarNovoLixo();
            }
        }
        checarColisao();
    }
    
    private void checarColisao() {
        if (!jogador.carregandoLixo) {
            Rectangle boundsJogador = new Rectangle(jogador.x, jogador.y, jogador.largura, jogador.altura);
            Rectangle boundsLixo = new Rectangle(lixoAtual.x, lixoAtual.y, 50, 50);

            if (boundsJogador.intersects(boundsLixo)) {
                jogador.pegarLixo(lixoAtual);
            }
        }
    }
    
    private void tentarSoltarLixo() {
        if (jogador.carregandoLixo) {
            Rectangle boundsJogador = new Rectangle(jogador.x, jogador.y, jogador.largura, jogador.altura);
            Lixo.Tipo tipoLixo = jogador.lixoCarregado.tipo;
            boolean acertou = false;
            boolean sobreAlgumaLixeira = false;

            if (tipoLixo == Lixo.Tipo.PAPEL && boundsJogador.intersects(lixeiraAzul)) acertou = true;
            if (tipoLixo == Lixo.Tipo.PLASTICO && boundsJogador.intersects(lixeiraVermelha)) acertou = true;
            if (tipoLixo == Lixo.Tipo.VIDRO && boundsJogador.intersects(lixeiraVerde)) acertou = true;
            if (tipoLixo == Lixo.Tipo.METAL && boundsJogador.intersects(lixeiraAmarela)) acertou = true;

            if (boundsJogador.intersects(lixeiraAzul) || boundsJogador.intersects(lixeiraVermelha) || 
                boundsJogador.intersects(lixeiraVerde) || boundsJogador.intersects(lixeiraAmarela)) {
                sobreAlgumaLixeira = true;
            }

            if (acertou) {
                pontuacao += 10;
                jogador.soltarLixo();
                gerarNovoLixo();
            } else if (sobreAlgumaLixeira) {
                vidas--;
                iniciarTremor();
                verificarFimDeJogo();
                jogador.soltarLixo();
                if(estadoAtual == Estado.JOGANDO) {
                    gerarNovoLixo();
                }
            }
        }
    }

    private void verificarFimDeJogo() {
        if (vidas <= 0) {
            estadoAtual = Estado.FIM_DE_JOGO;
        }
    }
}