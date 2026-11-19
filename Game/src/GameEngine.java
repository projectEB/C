import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class GameEngine extends JPanel implements ActionListener, KeyListener {

    private Bird bird;

    private ArrayList<Pipe> pipes;

    private Timer timer;
    //private Random random;

    private int check = 0;
    private int screenWidth = 800;
    private int screenHeight = 600;

    private int pipeWidth = 70;
    private int pipeGap = 180;

    private int pipeSpawnTimer = 0;
    private int pipeDistance = 500;

    private int[] randomHeights = new int[33];

    private boolean gameOver = false;
    private ScoreTracker scoreTracker;
    private JButton button = new JButton("RESTART");

    public GameEngine() {

        bird = new Bird(150, 250);

        pipes = new ArrayList<>();
        scoreTracker = new ScoreTracker();

        //random = new Random();
        

        setBackground(Color.CYAN);

        setFocusable(true);
        addKeyListener(this);

        button.setBounds(300, 200, 180, 100);
        button.setBackground(Color.RED);
        button.setForeground(Color.YELLOW);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setVisible(false);
    
        button.addActionListener(a -> {
            resetGame();
        });
    
        this.setLayout(null);
        this.add(button);

        timer = new Timer(16, this);
        timer.start();
    }

    // Game loop
    @Override
    public void actionPerformed(ActionEvent e) {


        if (gameOver) {
            button.setVisible(true);
            repaint();
            return;
        }

        
        bird.update();

    
        pipeSpawnTimer++;

        if (pipes.isEmpty() || 
        pipes.get(pipes.size() - 1).x <= screenWidth - pipeDistance) {

            int topHeight = 50 + (int)(250*Math.random()+1);

            int bottomY = topHeight + pipeGap;

            int bottomHeight = screenHeight - bottomY;

            pipes.add(new Pipe(
                screenWidth,
                0,
                topHeight,
                true
            ));

            pipes.add(new Pipe(
                screenWidth,
                bottomY,
                bottomHeight,
                false
            ));

            pipeSpawnTimer = 0;
        }

        
        for (Pipe pipe : pipes) {
            pipe.move();
        }

        for (Pipe pipe : pipes) {

            if (!pipe.isTop && !pipe.scored &&
                pipe.x + pipe.width < bird.x) {
        
                scoreTracker.addPoint();
                pipe.scored = true;
            }
        }

        
        pipes.removeIf(pipe -> pipe.x + pipe.width < 0);

      
        collision();

        repaint();
    }

    
    public void collision() {

        
        if (bird.y < 0 || bird.y + bird.height > screenHeight) {
            gameOver = true;
        }

        
        for (Pipe pipe : pipes) {

            if (bird.getBounds().intersects(pipe.getBounds())) {
                gameOver = true;
                break;
            }
        }
    }


    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Color darkgreen = new Color(0,100,0);

        
        g.setColor(Color.YELLOW);

        g.fillOval(
            bird.x,
            bird.y,
            bird.width,
            bird.height
        );

   
        g.setColor(darkgreen);

        for (Pipe pipe : pipes) {

            g.fillRect(
                pipe.x,
                pipe.y,
                pipe.width,
                pipe.height
            );
        }


        check++;
        if (check % 20 == 0) {
            for (int i = 0; i < randomHeights.length; i++) {
                randomHeights[i] = (int)(75 * Math.random() + 1);
                }
            }
        
        g.setColor(Color.WHITE);
        for (int i = 0, idx = 0; i < 825; i += 25, idx++) {
            int x = randomHeights[idx];
            g.fillOval(800 - i, 515 - x, 50, x);
        }
        
        g.setColor(Color.GREEN);
        g.fillRect(0,515,800,85);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 35));
        
        g.drawString("Score: " + scoreTracker.getScore(), 30, 50);
        
        g.setFont(new Font("Arial", Font.BOLD, 20));
        
        g.drawString("Best: " + scoreTracker.getHighScore(), 30, 80);

        if (gameOver) {

            /*g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));

            g.drawString("GAME OVER", 270, 300);*/
        }
    }

    public void resetGame(){
        gameOver = false;
        button.setVisible(false);
        bird.y = 250;
        bird.x = 150;
        bird.velocity = 0;
        pipes.clear();
        pipeSpawnTimer = 0;

        scoreTracker.reset();

        repaint();
    }


    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameOver) {
            bird.flap();
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT && gameOver){
            gameOver = false;
            resetGame();
            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}
