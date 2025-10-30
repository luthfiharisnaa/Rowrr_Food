import greenfoot.*;

public class MainButton extends Actor {
    public MainButton() {
        setImage(new GreenfootImage("Main", 30, Color.WHITE, new Color(0,0,0,128)));
    }

    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            Greenfoot.setWorld(new StartScreen()); // pindah ke StartScreen
        }
    }
}
