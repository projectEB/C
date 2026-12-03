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
    private int speed = 5;
    private LevelManager level;
    private LivesTracker lives;
    private int invincibilityFrames = 0;


    private int[] randomHeights = new int[33];

    private boolean gameOver = false;
    private ScoreTracker scoreTracker;
    private JButton button = new JButton("RESTART");

    public GameEngine() {

        bird = new Bird(150, 250);
        

        pipes = new ArrayList<>();
        scoreTracker = new ScoreTracker();
        level = new LevelManager(scoreTracker);
        lives = new LivesTracker();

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
                true,
                level.getSpeed()
            ));

            pipes.add(new Pipe(
                screenWidth,
                bottomY,
                bottomHeight,
                false,
                level.getSpeed()
            ));

            pipeSpawnTimer = 0;
        }

        
        for (Pipe pipe : pipes) {
            pipe.move();
        }

        for (Pipe pipe : pipes) {

            if (!pipe.isTop && !pipe.scored &&
                pipe.x + pipe.width < bird.x) {
        
                if (level.getLevel() < 4) {
                    scoreTracker.addPoint();
                }
                else {
                    scoreTracker.doubleAdd();
                }
                pipe.scored = true;
                level.updateLevel();
                level.updateSpeed();
            }
        }

        
        pipes.removeIf(pipe -> pipe.x + pipe.width < 0);

      
        collision();

        repaint();
    }

    
    public void collision() {

        if (bird.y < 0) {
            lives.removePoint();
            
            if (lives.getLives() <= 0) {
                gameOver = true;
            } else {
                
                bird.y = screenHeight / 2;
                bird.velocity = 0; 
                invincibilityFrames = 60;
            }
        }

        
        if (bird.y + bird.height > screenHeight) {
            lives.removePoint();
            
            if (lives.getLives() <= 0) {
                gameOver = true;
            } else {
                
                bird.y = screenHeight / 2;
                bird.velocity = 0; 
                invincibilityFrames = 60;
            }
        }


        
        if (invincibilityFrames > 0) {
            invincibilityFrames--;
        }

       
        for (Pipe pipe : pipes) {
            if (bird.getBounds().intersects(pipe.getBounds())) {
                if (invincibilityFrames == 0) {
                    lives.removePoint();
                    invincibilityFrames = 60;
                    
                    if (lives.getLives() <= 0) {
                        gameOver = true;
                    }
                }
                break;
            }
        }

    }


    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Color darkgreen = new Color(0,100,0);

        if (level.getLevel()==0) {
            setBackground(Color.CYAN);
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

            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Lives: " + lives.getLives(), 140, 80);

            if (gameOver) {

                /*g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 40));

                g.drawString("GAME OVER", 270, 300);*/
            }
        }
        else if (level.getLevel() == 1) {
            setBackground(Color.GRAY);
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
            Color brown = new Color(165,42,42);
            
            g.setColor(brown);
            g.fillRect(0,515,800,85);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Score: " + scoreTracker.getScore(), 30, 50);
            
            g.setFont(new Font("Arial", Font.BOLD, 20));
            
            g.drawString("Best: " + scoreTracker.getHighScore(), 30, 80);

            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Lives: " + lives.getLives(), 140, 80);

            if (gameOver) {

                /*g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 40));

                g.drawString("GAME OVER", 270, 300);*/
            }
        }
        else if (level.getLevel() == 2) {
            Color lightblack = new Color(44,45,45);
            setBackground(lightblack);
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
            
            g.setColor(Color.GRAY);
            for (int i = 0, idx = 0; i < 825; i += 25, idx++) {
                int x = randomHeights[idx];
                g.fillOval(800 - i, 515 - x, 50, x);
            }
            Color silver = new Color(192,192,192);
            
            g.setColor(silver);
            g.fillRect(0,515,800,85);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Score: " + scoreTracker.getScore(), 30, 50);
            
            g.setFont(new Font("Arial", Font.BOLD, 20));
            
            g.drawString("Best: " + scoreTracker.getHighScore(), 30, 80);

            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Lives: " + lives.getLives(), 140, 80);

            if (gameOver) {

                /*g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 40));

                g.drawString("GAME OVER", 270, 300);*/
            }
        }
        else if (level.getLevel() == 3) {
            Color orange = new Color(255,140,0);
            setBackground(orange);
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
            
            g.setColor(Color.CYAN);
            for (int i = 0, idx = 0; i < 825; i += 25, idx++) {
                int x = randomHeights[idx];
                g.fillOval(800 - i, 515 - x, 50, x);
            }
            Color darkred = new Color(139,0,0);
            
            g.setColor(darkred);
            g.fillRect(0,515,800,85);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Score: " + scoreTracker.getScore(), 30, 50);
            
            g.setFont(new Font("Arial", Font.BOLD, 20));
            
            g.drawString("Best: " + scoreTracker.getHighScore(), 30, 80);

            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Lives: " + lives.getLives(), 140, 80);

            if (gameOver) {

                /*g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 40));

                g.drawString("GAME OVER", 270, 300);*/
            }
        }
        else if (level.getLevel() >= 4) {
            setBackground(Color.BLACK);
            g.setColor(Color.YELLOW);

            g.fillOval(
                bird.x,
                bird.y,
                bird.width,
                bird.height
            );


            Color gold = new Color(255,215,0);
            g.setColor(gold);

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
            
            g.setColor(Color.YELLOW);
            for (int i = 0, idx = 0; i < 825; i += 25, idx++) {
                int x = randomHeights[idx];
                g.fillOval(800 - i, 515 - x, 50, x);
            }
            Color darkred = new Color(139,0,0);
            
            g.setColor(Color.GRAY);
            g.fillRect(0,515,800,85);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Score: " + scoreTracker.getScore(), 30, 50);
            
            g.setFont(new Font("Arial", Font.BOLD, 20));
            
            g.drawString("Best: " + scoreTracker.getHighScore(), 30, 80);

            g.setFont(new Font("Arial", Font.BOLD, 35));
            
            g.drawString("Lives: " + lives.getLives(), 140, 80);

            if (gameOver) {

                /*g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 40));

                g.drawString("GAME OVER", 270, 300);*/
            }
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
        level.reset();
        lives.reset();

        repaint();
    }


    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameOver) {
            bird.flap();
        }

        if (e.getKeyCode() == KeyEvent.VK_UP && !gameOver && level.getLevel()>=3){
            bird.microFlap();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}
