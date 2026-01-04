import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
class menu extends JMenuBar {
    private Game g;
    menu(Game g){
        this.g=g;
        JMenu menu=new JMenu("New game");
        JMenuItem item0=new JMenuItem("Restart");
        JMenu submenu=new JMenu("Stage");
        JMenuItem item=new JMenuItem("User choice");
        JMenuItem item1=new JMenuItem("Easy");
        JMenuItem item2=new JMenuItem("Medium");
        JMenuItem item3=new JMenuItem("Hard");

        item.addActionListener(e->setDifficulty("User choice"));
        item0.addActionListener(e->setDifficulty("Restart"));
        item1.addActionListener(e->setDifficulty("Easy"));
        item2.addActionListener(e->setDifficulty("Medium"));
        item3.addActionListener(e->setDifficulty("Hard"));

        submenu.add(item);
        submenu.add(item1);
        submenu.add(item2);
        submenu.add(item3);
        menu.add(submenu);
        menu.add(item0);
        add(menu);

        setBorder(new EmptyBorder(4,6,4,4));
        setBackground(new Color(190, 74, 173));
        item.setFont(new Font("Arial",Font.PLAIN,16));
        item0.setFont(new Font("Arial",Font.PLAIN,16));
        item1.setFont(new Font("Arial",Font.PLAIN,16));
        item2.setFont(new Font("Arial",Font.PLAIN,16));
        item3.setFont(new Font("Arial",Font.PLAIN,16));
        submenu.setFont(new Font("Arial",Font.PLAIN,16));
        menu.setFont(new Font("Arial",Font.BOLD,16));
    }
    private void setDifficulty(String difficulty){
        g.setdifficulty(difficulty);
        g.resetGame();
    }
}

