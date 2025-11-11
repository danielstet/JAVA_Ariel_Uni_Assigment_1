package part5;

import biuoop.DrawSurface;

import java.util.Collection;
import java.util.LinkedList;

public class SpriteCollection {

    Collection<Sprite> spriteCollection;

    public SpriteCollection(){
        this.spriteCollection = new LinkedList<>();
    }

    public void addSprite(Sprite s){
            this.spriteCollection.add(s);
    }

    // call timePassed() on all sprites.
    public void notifyAllTimePassed(){
        for (Sprite s : spriteCollection){
            s.timePassed();
        }
    }

    // call drawOn(d) on all sprites.
    public void drawAllOn(DrawSurface d){
        for (Sprite s : spriteCollection){
            s.drawOn(d);
        }
    }
}
