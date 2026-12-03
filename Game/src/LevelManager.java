public class LevelManager {
    
    private int level;
    private int speed;
    private ScoreTracker score;
    public LevelManager(ScoreTracker score) {
        level = 0;
        speed = 5;
        this.score = score;
    }

    public void updateLevel(){
        if (score.getScore() % 10 == 0) {
            level+=1;
        }
        System.out.println(level);
    }


    public void updateSpeed() {
       if (level == 1) {
        speed = 7;
       }
       if (level == 2) {
        speed = 10;
       }
       if (level == 3) {
        speed = 13;
       }
       if (level == 4) {
        speed = 18;
       }
    }

    public int getLevel() {
        return level;
    }

    public int getSpeed(){
        return speed;
    }

    public void reset(){
        level = 0;
        speed = 5;
    }


    
}
