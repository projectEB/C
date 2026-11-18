import javax.swing.JFrame;

public class Main {
   public static void main(String[] args) {

       JFrame frame = new JFrame("Flappy Bird");

       frame.setSize(800, 600);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
       frame.setResizable(false);
       frame.setLocationRelativeTo(null);

       GameEngine game = new GameEngine();

       frame.add(game);

       frame.setVisible(true);
  
       game.requestFocusInWindow();  
       
   }    
}       
