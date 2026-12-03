public class LivesTracker {
    private int lives = 3;

    public void removePoint() {
        lives--;
    }

    public int getLives() {
        return lives;
    }


    public void reset() {
        lives = 3;
    }
    
}
