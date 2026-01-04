import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.Random;
class Game extends JPanel{
    public Random r=new Random();
    int moves;
    int target;
    int sum;
    int m;
    int n;
    JLabel movesL;
    JLabel sumL;
    JLabel targetL;
    JButton button;
    JButton previous;
    Game() {
        m=10;
        n=10;
        moves=20;
        sum=0;
        target=20;
        setLayout(new BorderLayout());
        JPanel panel1=new JPanel(new BorderLayout());

        JPanel top=new JPanel(new BorderLayout());
        top.setBackground(new Color(124,199,188));
        movesL=new JLabel("Moves:"+moves);
        movesL.setFont(new Font("Arial", Font.PLAIN, 25));
        JPanel tp=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tp.setBackground(new Color(124,199,188));
        tp.add(movesL);
        top.add(tp, BorderLayout.EAST);

        targetL=new JLabel("Target:"+target);
        targetL.setFont(new Font("Arial", Font.PLAIN, 25));
        JPanel lp=new JPanel(new FlowLayout(FlowLayout.LEFT));
        lp.setBackground(new Color(124,199,188));
        lp.add(targetL);
        top.add(lp, BorderLayout.WEST);
        panel1.add(top, BorderLayout.NORTH);

        JPanel bottom=new JPanel(new BorderLayout());
        bottom.setBackground(new Color(124,199,188));
        sumL=new JLabel("Sum:"+sum);
        sumL.setFont(new Font("Arial", Font.PLAIN, 25));
        JPanel bp=new JPanel(new FlowLayout(FlowLayout.CENTER));
        bp.setBackground(new Color(124,199,188));
        bp.add(sumL);
        bottom.add(bp, BorderLayout.CENTER);
        panel1.add(bottom, BorderLayout.AFTER_LAST_LINE);

        button=new JButton();
        button.setLayout(new GridLayout(10, 10));
        button.setFocusable(false);
        button.setEnabled(false);
        panel1.setBackground(new Color(124, 199, 188));
        panel1.add(button, BorderLayout.CENTER);

        JButton saveb=new JButton("Save");
        JButton loadb=new JButton("Load");
        saveb.addActionListener(e->saveToFile());
        saveb.setBackground(new Color(124,199,188));
        loadb.addActionListener(e->loadFromFile());
        loadb.setBackground(new Color(124,199,188));

        JPanel savepanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
        savepanel.setBackground(new Color(124,199,188));
        savepanel.add(saveb);
        bottom.add(savepanel, BorderLayout.WEST);

        JPanel loadpanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        loadpanel.setBackground(new Color(124,199,188));
        loadpanel.add(loadb);
        bottom.add(loadb, BorderLayout.EAST);

        add(panel1);
        Play();
    }
    public void Play(){
        button.removeAll();
        button.setBackground(new Color(103, 185, 173));
        Font font=new Font("Arial",Font.PLAIN,25);
        for (int i=1;i<=m;i++) {
            for (int j=1;j<=n;j++) {
                int num=r.nextInt(9)+1;
                JButton buttons=new JButton(""+num);
                buttons.setFont(font);
                buttons.setBackground(new Color(103, 185, 173));
                buttons.setFocusable(false);
                int row=i;
                int col=j;
                buttons.addActionListener(e -> {
                    JButton newbutton=(JButton) e.getSource();
                    String newbText=newbutton.getText();
                    if (previous != null) {
                        int previuosVal = Integer.parseInt(previous.getText());
                        int currentVal = Integer.parseInt(newbText);
                        Component[] components = button.getComponents();
                        for (int k = 1; k <= components.length; k++) {
                            JButton currentB = (JButton) components[k - 1];
                            currentB.setEnabled(false);
                            currentB.setBackground(new Color(103, 185, 173));
                        }
                        for (int k = 1; k <= components.length; k++) {
                            JButton currentB = (JButton) components[k - 1];
                            int currentInd=button.getComponentZOrder(currentB);
                            int currentr = currentInd / n+1;
                            int currentc = currentInd % n+1;
                            if(((currentr%row==0 && currentc%col==0) || (currentr%previuosVal==0 && currentc%previuosVal==0) || (currentr%currentVal==0 && currentc%currentVal==0))){
                                currentB.setEnabled(true);
                                currentB.setBackground(new Color(103, 185, 173));
                            } else {
                                currentB.setEnabled(false);
                            }
                        }
                        moves--;
                        movesL.setText(("Moves:" + moves));
                        sum += num;
                        sumL.setText("Sum:" + sum);
                        WinLose();
                    } else {
                        previous = newbutton;
                        int firstVal = Integer.parseInt(newbText);
                        Component[] components = button.getComponents();
                        for (int k = 1; k <= components.length; k++) {
                            JButton currentB = (JButton) components[k - 1];
                            currentB.setEnabled(false);
                            int currentIndex = button.getComponentZOrder(currentB);
                            int currentRow = currentIndex / n + 1;
                            int currentCol = currentIndex % n + 1;
                            if(currentRow%firstVal==0 || currentCol%firstVal==0) {
                                currentB.setEnabled(true);
                                currentB.setBackground(new Color(103, 185, 173));
                            } else {
                                currentB.setEnabled(false);
                            }
                        }
                    }
                    previous.setEnabled(false);
                    newbutton.setEnabled(false);
                });
                button.add(buttons);
            }
        }
    }
    public void WinLose(){
        if(sum==target) {
            JOptionPane.showMessageDialog(null,"You won!","WIN :)",JOptionPane.PLAIN_MESSAGE);
            System.exit(0);
        }else if(target<sum || moves==0){
            int deviation=0;
            if(target>sum){
                deviation=target-sum;
            }else if(sum>target){
                deviation=sum-target;
            }
            JOptionPane.showMessageDialog(null,"You lost!","LOSE :(",JOptionPane.PLAIN_MESSAGE);
            JOptionPane.showMessageDialog(null,"The deviation from the target is "+deviation,"Deviation",JOptionPane.PLAIN_MESSAGE);
            System.exit(0);
        }
    }
    public void saveToFile(){
        try{
            FileWriter file=new FileWriter("src/savegame.txt");
            PrintWriter writer=new PrintWriter(file);
            //to save the game state to the text file
            writer.println("Moves:"+moves);
            writer.println("Target:"+target);
            writer.println("Sum:"+sum);
            writer.println("m:"+m);
            writer.println("n:"+n);
            writer.close();
            JOptionPane.showMessageDialog(null,"Game is saved","SAVE",JOptionPane.PLAIN_MESSAGE);
        } catch (IOException ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null,"error","error",JOptionPane.ERROR_MESSAGE);
        }
    }
    public void loadFromFile(){
        try{
            File file=new File("src/savegame.txt");
            FileReader f=new FileReader(file);
            BufferedReader reader=new BufferedReader(f);
            //loading the game state data from the text file
            moves=Integer.parseInt(reader.readLine().substring(6));  // removes the label-remains only the number
            target=Integer.parseInt(reader.readLine().substring(7));
            sum=Integer.parseInt(reader.readLine().substring(4));
            m=Integer.parseInt(reader.readLine().substring(2));
            n=Integer.parseInt(reader.readLine().substring(2));
            movesL.setText("Moves:"+moves);
            targetL.setText("Target:"+target);
            sumL.setText("Sum:"+sum);
            reader.close();
            JOptionPane.showMessageDialog(null,"Game is loaded","LOAD",JOptionPane.PLAIN_MESSAGE);
        } catch (IOException | NumberFormatException ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null,"Saved game is not found","LOAD",JOptionPane.WARNING_MESSAGE);
        }
    }
    public void resetGame(){
        for(int i=1;i<button.getComponentCount();i++){
            Component c=button.getComponent(i);
            if(c instanceof JButton){
                JButton b=(JButton) c;
                b.setEnabled(true);
            }
        }
    }
    public void setdifficulty(String difficulty){
        switch(difficulty) {
            case "Easy":
                m=Integer.parseInt(JOptionPane.showInputDialog(null,"Insert number of rows if you want to change:","",JOptionPane.QUESTION_MESSAGE));
                n=Integer.parseInt(JOptionPane.showInputDialog(null,"Insert number of columns if you want to change:","",JOptionPane.QUESTION_MESSAGE));
                moves=10;
                target=13;
                sum=0;
                button.setLayout(new GridLayout(m,n));
                break;
            case "Medium":
                m=Integer.parseInt(JOptionPane.showInputDialog(null,"Insert number of rows if you want to change:","",JOptionPane.QUESTION_MESSAGE));
                n=Integer.parseInt(JOptionPane.showInputDialog(null,"Insert number of columns if you want to change:","",JOptionPane.QUESTION_MESSAGE));
                moves=15;
                target=20;
                sum=0;
                button.setLayout(new GridLayout(m,n));
                break;
            case "Hard":
                m=Integer.parseInt(JOptionPane.showInputDialog(null,"Insert number of rows if you want to change:","",JOptionPane.QUESTION_MESSAGE));
                n=Integer.parseInt(JOptionPane.showInputDialog(null,"Insert number of columns if you want to change:","",JOptionPane.QUESTION_MESSAGE));
                moves=15;
                target=25;
                sum=0;
                button.setLayout(new GridLayout(m,n));
                break;
            case "Restart":
                moves=20;
                target=20;
                sum=0;
                break;
            case "User choice":
                sum=0;
                try{
                    m=Integer.parseInt(JOptionPane.showInputDialog(null,"rows","",JOptionPane.QUESTION_MESSAGE));
                    n=Integer.parseInt(JOptionPane.showInputDialog(null,"columns","",JOptionPane.QUESTION_MESSAGE));
                    moves=Integer.parseInt(JOptionPane.showInputDialog(null,"Inset number of moves:","Moves",JOptionPane.QUESTION_MESSAGE));
                    target=Integer.parseInt(JOptionPane.showInputDialog(null,"Input target:","Target",JOptionPane.QUESTION_MESSAGE));
                    button.setLayout(new GridLayout(m,n));
                }catch (NumberFormatException ignored){}
                break;
        }
        Play();
        movesL.setText("Moves:"+moves);
        targetL.setText("Target:"+target);
        sumL.setText("Sum:"+sum);
    }
}