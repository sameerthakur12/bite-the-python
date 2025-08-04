package snakeGame;

import javax.swing.*;

public class SnakeGame extends JFrame {
    SnakeGame() {
        super("Snake Game");
        add(new Board());
        pack(); // use to refresh like nodemon

        // setLocation(700, 250); //JFrame location through cordinates
        
        setLocationRelativeTo(null); // make position relative to window
        setVisible(true); // make JFrame visible

        setResizable(false);
    }

    public static void main(String[] args) {
        new SnakeGame();
    }
}