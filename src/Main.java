import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame=new JFrame();
        frame.setSize(600,600);
        frame.setBackground(new Color(124, 199, 188));
        frame.setLayout(new BorderLayout());

        Game game=new Game();
        menu menu=new menu(game);
        frame.setJMenuBar(menu);
        frame.add(game,BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}