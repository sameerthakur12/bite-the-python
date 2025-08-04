package snakeGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Board extends JPanel implements ActionListener {
    private Image apple;
    private Image dot;
    private Image head;

    private boolean inGame = true;

    private final int ALL_DOTS = 2500;
    private final int DOT_SIZE = 10;
    private final int RANDOM_POS = 29;

    private int appleX;
    private int appleY;

    private Timer timer;

    private final int imgPosX[] = new int[ALL_DOTS];
    private final int imgPosY[] = new int[ALL_DOTS];

    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;

    private int dots;

    Board() {
        setPreferredSize(new Dimension(500, 500));
        addKeyListener(new TAdapter());

        setBackground(new Color(0, 0, 0)); // Black Color through awt
        setFocusable(true);

        loadImages();
        initGame();
    }

    public void loadImages() {
        ImageIcon i1 = new ImageIcon(getClass().getResource("icons/apple.png")); // To get image from system and loader
                                                                                 // to get the image
        apple = i1.getImage();

        ImageIcon i2 = new ImageIcon(getClass().getResource("icons/dot.png"));
        dot = i2.getImage();

        ImageIcon i3 = new ImageIcon(getClass().getResource("icons/head.png"));
        head = i3.getImage();
    }

    public void initGame() {
        dots = 3;
        for (int i = 0; i < dots; i++) {
            imgPosX[i] = 50 - i * DOT_SIZE;
            imgPosY[i] = 50;
        }
        locateApple();

        timer = new Timer(104, this);
        timer.start();
    }

    public void locateApple() {
        int random = (int) (Math.random() * RANDOM_POS);
        appleX = random * DOT_SIZE;
        random = (int) (Math.random() * RANDOM_POS);
        appleY = random * DOT_SIZE;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        draw(g);
    }

    public void draw(Graphics g) {
        if(inGame)
        {
            g.drawImage(apple, appleX, appleY, this);
            for (int i = 0; i < dots; i++) {
                if (i == 0)
                    g.drawImage(head, imgPosX[i], imgPosY[i], this);
                else
                    g.drawImage(dot, imgPosX[i], imgPosY[i], this);
            }
            Toolkit.getDefaultToolkit().sync();
        }
        else{
            gameOver(g);
        }
    }

    public void move() {
        for (int i = dots; i > 0; i--) {
            imgPosX[i] = imgPosX[i - 1];
            imgPosY[i] = imgPosY[i - 1];
        }
        if (leftDirection) {
            imgPosX[0] = imgPosX[0] - DOT_SIZE;
        }
        if (rightDirection) {
            imgPosX[0] = imgPosX[0] + DOT_SIZE;
        }
        if (upDirection) {
            imgPosY[0] = imgPosY[0] - DOT_SIZE;
        }
        if (downDirection) {
            imgPosY[0] = imgPosY[0] + DOT_SIZE;
        }

    }

    public void checkApple()
    {
        if((imgPosX[0] == appleX) && imgPosY[0] == appleY)
        {
            dots++;
            locateApple();
        }
            
    }

    public void checkCollision()
    {
        for (int i = dots; i > 0; i--) 
        {
            if ((i > 4) && (imgPosX[0] == imgPosX[i]) && (imgPosY[0] == imgPosY[i])) {
                inGame = false;
            }    
        }

        if(imgPosX[0] >= 500 || imgPosY[0] >= 500 || imgPosX[0] < 0 || imgPosY[0] < 0)
            inGame = false;
        
        if(!inGame)
            timer.stop();
    }

    public void gameOver(Graphics g) 
    {
        String msg = "Game Over";
        Font font = new Font("SAN_SERIF", Font.BOLD, 14);
        FontMetrics metrices = getFontMetrics(font);
        g.setColor(Color.WHITE);
        g.setFont(font);

        g.drawString(msg, (500-metrices.stringWidth(msg))/2, 500/2);
    }

    public void actionPerformed(ActionEvent ae) {
        if(inGame){
            checkCollision();
            checkApple();
            move();
        }

        repaint();
    }

    public class TAdapter extends KeyAdapter {
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT && !rightDirection) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if (key == KeyEvent.VK_RIGHT && !leftDirection) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if (key == KeyEvent.VK_UP && !downDirection) {
                upDirection = true;
                leftDirection = false;
                rightDirection = false;
            }

            if (key == KeyEvent.VK_DOWN && !upDirection) {
                downDirection = true;
                leftDirection = false;
                rightDirection = false;
            }
        }
    }

}
