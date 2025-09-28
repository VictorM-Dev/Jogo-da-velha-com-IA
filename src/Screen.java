import javax.swing.*;
import java.awt.*;

public class Screen extends JFrame{
    //Variáveis de controle lógico
    private int escolhaDoTipo = 0;
    private int[][] jogadas = {{2,2,2},{2,2,2},{2,2,2}};
    private int jogadorUm, jogadorDois, empatadoValor;
    private int modoDeJogo = 0;

    //Criação de cor e fonte
    private Color primary = new Color(0, 0, 0);
    private Color secundary = new Color(20, 255, 0);
    private Color mid = new Color(14, 129, 0);

    Font placarFont = new Font("Arial", Font.BOLD, 40);

    //Criação dos ícones
    ImageIcon botaoX = new ImageIcon("C:\\Users\\medei\\OneDrive\\Documentos\\Programação\\Java\\Jogo da velha com IA\\src\\icons\\x.png");
    ImageIcon botao0 = new ImageIcon("C:\\Users\\medei\\OneDrive\\Documentos\\Programação\\Java\\Jogo da velha com IA\\src\\icons\\0.png");

    //Criação de botão
    JButton botao11 = new JButton();
    JButton botao12 = new JButton();
    JButton botao13 = new JButton();
    JButton botao21 = new JButton();
    JButton botao22 = new JButton();
    JButton botao23 = new JButton();
    JButton botao31 = new JButton();
    JButton botao32 = new JButton();
    JButton botao33 = new JButton();

    JButton[][] botoes = {
            {botao11, botao12, botao13},
            {botao21, botao22, botao23},
            {botao31, botao32, botao33}
    };

    JButton jogador1= new JButton();
    JButton jogador2 = new JButton();
    JButton empatado = new JButton();

    JButton JogadorDeX = new JButton();
    JButton JogadorDe0 = new JButton();

    Screen(String nome){
        //Chama de escolha inicial
        escolhaDoJogador();
        escolhaDoModoDeJogo();

        //Criação da tela principal
        setTitle(nome);
        getContentPane().setPreferredSize(new Dimension(500,600));
        getContentPane().setBackground(primary);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(estiloBotao(botao11, 75,75));
        add(estiloBotao(botao12, 205,75));
        add(estiloBotao(botao13, 335,75));

        add(estiloBotao(botao21, 75,205));
        add(estiloBotao(botao22, 205,205));
        add(estiloBotao(botao23, 335,205));

        add(estiloBotao(botao31, 75,325));
        add(estiloBotao(botao32, 205,325));
        add(estiloBotao(botao33, 335,325));

        jogador1.setEnabled(false);
        jogador1.setBounds(75,445,100,70);
        jogador1.setBackground(mid);
        add(jogador1);
        JogadorDeX.setEnabled(false);
        JogadorDeX.setIcon(redimenciona(botaoX, 20,20));
        JogadorDeX.setBounds(75,515,100,30);
        JogadorDeX.setBackground(mid);
        add(JogadorDeX);

        empatado.setEnabled(false);
        empatado.setBounds(205,445,100,70);
        empatado.setBackground(mid);
        add(empatado);

        jogador2.setEnabled(false);
        jogador2.setBounds(335,445,100,70);
        jogador2.setBackground(mid);
        add(jogador2);
        JogadorDe0.setEnabled(false);
        JogadorDe0.setIcon(redimenciona(botao0, 20,20));
        JogadorDe0.setBounds(335,515,100,30);
        JogadorDe0.setBackground(mid);
        add(JogadorDe0);

        //Adiciona a lógica aos botões
        botao11.addActionListener(e -> realizaJogada(11, botao11));
        botao12.addActionListener(e -> realizaJogada(12, botao12));
        botao13.addActionListener(e -> realizaJogada(13, botao13));

        botao21.addActionListener(e -> realizaJogada(21, botao21));
        botao22.addActionListener(e -> realizaJogada(22, botao22));
        botao23.addActionListener(e -> realizaJogada(23, botao23));

        botao31.addActionListener(e -> realizaJogada(31, botao31));
        botao32.addActionListener(e -> realizaJogada(32, botao32));
        botao33.addActionListener(e -> realizaJogada(33, botao33));

        //Torna a tela visível
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    //Métode de estilo do botão
    private JButton estiloBotao(JButton botaoEstilo, int X, int Y){
        botaoEstilo.setBounds(X, Y, 100,100);
        botaoEstilo.setBackground(secundary);
        botaoEstilo.setFocusPainted(false);
        return botaoEstilo;
    }

    public ImageIcon redimenciona(ImageIcon imagem, int X, int Y){
        Image imageTemp = imagem.getImage().getScaledInstance(X,Y, Image.SCALE_SMOOTH);
        ImageIcon imageIconTemp = new ImageIcon(imageTemp);
        return  imageIconTemp;
    }

    private void realizaJogada(int posicao, JButton botao){
        ImageIcon mudanca = new ImageIcon();
        if(escolhaDoTipo == 0) mudanca = redimenciona(botaoX,80,80);
        else mudanca = redimenciona(botao0,80,80);

        int cordenada1 = (posicao/10)-1;
        int cordenada2 = (posicao%10)-1;

        if(botao.getIcon() == null){
            botao.setIcon(mudanca);
            jogadas[cordenada1][cordenada2] = escolhaDoTipo;
            if(modoDeJogo == 0) escolhaDoTipo = escolhaDoTipo == 1 ? 0 : 1;
            if(modoDeJogo == 1) ia();
        } else {
            JOptionPane.showMessageDialog(null, "Já tem uma peça nesse campo");
        }

        if(verificaGanhanador()==0){
            JOptionPane.showMessageDialog(null,"O vencedor é X");
            jogadorUm++;
            placar();
        } else if(verificaGanhanador() == 1){
            JOptionPane.showMessageDialog(null,"O vencedor é 0");
            jogadorDois++;
            placar();
        } else if (deuVelha() == 9){
            JOptionPane.showMessageDialog(null,"Empatou");
            empatadoValor++;
            placar();
        };

        repaint();
    }

    private void escolhaDoJogador(){
        String[] opcoes = {"X", "O"};
        int escolha = JOptionPane.showOptionDialog(
            null,
            "Escolha sua peça:",
            "Jogo da Velha com IA",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcoes,
                null
        );
        escolhaDoTipo = escolha;
    }

    private void escolhaDoModoDeJogo(){
        String[] opcoes = {"PVP", "PVC"};
        int escolha = JOptionPane.showOptionDialog(
                null,
                "Escolha o modo de jogo:",
                "Jogo da Velha com IA",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                null
        );
        modoDeJogo = escolha;
    }

    private int verificaGanhanador() {
        for (int i = 0; i < 3; i++) {
            if (jogadas[i][0] != 2 && jogadas[i][0] == jogadas[i][1] && jogadas[i][0] == jogadas[i][2]) {
                return jogadas[i][0];
            }
        }
        for (int i = 0; i < 3; i++) {
            if (jogadas[0][i] != 2 && jogadas[0][i] == jogadas[1][i] && jogadas[0][i] == jogadas[2][i]) {
                return jogadas[0][i];
            }
        }

        if (jogadas[0][0] != 2 && jogadas[0][0] == jogadas[1][1] && jogadas[0][0] == jogadas[2][2]) {
            return jogadas[0][0];
        }

        if (jogadas[0][2] != 2 && jogadas[0][2] == jogadas[1][1] && jogadas[0][2] == jogadas[2][0]) {
            return jogadas[0][2];
        }

        return 2;
    }

    private int deuVelha(){
        int contador = 0;
        for(int i=0; i<3; i++){
            for (int j=0; j<3; j++){
                if(jogadas[i][j] != 2) contador++;
            }
        }
        return contador;
    }

    private void placar(){
        jogador1.setFont(placarFont);
        jogador2.setFont(placarFont);
        empatado.setFont(placarFont);

        jogador1.setText(String.format("%d", jogadorUm));
        jogador2.setText(String.format("%d", jogadorDois));
        empatado.setText(String.format("%d", empatadoValor));

        for(int i=0; i<3; i++){
            for (int j=0; j<3; j++){
                jogadas[i][j] = 2;
                botoes[i][j].setBackground(secundary);
                botoes[i][j].setIcon(null);
            }
        }
    }

    private void ia(){
        int verificador = 0;
        do{
            int aleX = (int)(Math.random() * 3);
            int aleY = (int)(Math.random() * 3);
            if(jogadas[aleX][aleY] == 2){
                jogadas[aleX][aleY] = (escolhaDoTipo == 0) ? 1 : 0;
                if(escolhaDoTipo == 0) botoes[aleX][aleY].setIcon(redimenciona(botao0,80,80));
                else botoes[aleX][aleY].setIcon(redimenciona(botaoX,80,80));
                verificador++;
            }
            if(deuVelha() == 9) break;
        } while (verificador == 0);
    }
}
