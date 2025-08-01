package snakeGame;
import javax.swing.*;
import java.awt.*;

public class Board extends JPanel
{
    private Image apple;
    private Image dot;
    private Image head;

    private final int imgPosX[] = new int[500];
    private final int imgPosY[] = new int[500];

    private int dots;
    Board()
    {
        setBackground(new Color(0,0,0)); // Black Color through awt
        setFocusable(true);


        loadImages();
        initGame();
    }    

    public void loadImages()
    {
        ImageIcon i1 = new ImageIcon(getClass().getResource("icons/apple.png"));             //To get image from system and loader to get the image
        apple = i1.getImage();
        
        ImageIcon i2 = new ImageIcon(getClass().getResource("icons/dot.png"));
        dot = i2.getImage();

        ImageIcon i3 = new ImageIcon(getClass().getResource("icons/head.png"));
        head = i3.getImage();
    }

    public void initGame()
    {
        dots = 3;
        for (int i = 0; i < dots; i++) 
        {

        }
    }
}
