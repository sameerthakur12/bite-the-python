package snakeGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Board extends JPanel implements ActionListener {
    private Image apple;
    private Image dot;
    private Image head;

    private final int ALL_DOTS = 2500;
    private final int DOT_SIZE = 10;
    private final int RANDOM_POS = 29;

    private int appleX;
    private int appleY;

    private Timer timer;

    private final int imgPosX[] = new int[500];
    private final int imgPosY[] = new int[500];

    private int dots;

    Board() {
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
            imgPosX[i] = 50;
            imgPosY[i] = 50 - i * DOT_SIZE;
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
        g.drawImage(apple, appleX, appleY, this);
        for (int i = 0; i < dots; i++) {
            if (i == 0)
                g.drawImage(head, imgPosX[i], imgPosX[i], this);
            else
                g.drawImage(dot, imgPosY[i], imgPosX[i], this);
        }
        Toolkit.getDefaultToolkit().sync();
    }

    public void actionPerformed(ActionEvent ae) {

    }

}
