public class ScoreTracker {

    private int score = 0;
    private int highScore = 0;

    public void addPoint() {
        score++;

        if (score > highScore) {
            highScore = score;
        }
    }

    public void doubleAdd() {
        score+=2;

        if (score > highScore) {
            highScore = score;
        }
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }

    public void reset() {
        score = 0;
    }
}
