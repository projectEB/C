import java.awt.Rectangle;

public class Bird {

   int x, y;
   int width = 50;
   int height = 50;

   double velocity = 0;
   double micro = -4.5;
   double gravity = 0.5;
   double flapStrength = -9;

   public Bird(int x, int y) {
       this.x = x;
       this.y = y;
   }

  
   public void flap() {
       velocity = flapStrength;
   }

  
   public void update() {
       velocity += gravity;
       y += velocity;
   }
   public void microFlap() {
        velocity = micro;
   }

  
   public Rectangle getBounds() {
       return new Rectangle(x, y, width, height);
   }
}

