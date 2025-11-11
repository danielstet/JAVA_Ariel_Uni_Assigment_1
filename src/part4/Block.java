package part4;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import part1.Point;
import part3.Ball;
import part3.Shape;
import part3.Velocity;
import part5.Sprite;

import java.awt.*;
import java.util.Random;

public class Block implements Collidable, Sprite {

    // Using Composition design pattern
    private Rectangle rect;
    private Color color;

    public Block(Rectangle rect) {
        this.rect = rect;
        this.color = Shape.get_rand_color();
    }
    public Block(Rectangle rect, Color color) {
        this.rect = rect;
        this.color = color;
    }

    @Override
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    // Notify the object that we collided with it at collisionPoint with
    // a given velocity.
    // The return is the new velocity expected after the hit (based on
    // the force the object inflicted on us).
    @Override
    public Velocity hit(Point collisionPoint, Velocity currentVelocity) {
        double left_X = rect.getUpperLeft().getX();
        double right_X = rect.getUpperLeft().getX() + rect.getWidth();
        double top_Y = rect.getUpperLeft().getY();
        double bottom_Y = rect.getUpperLeft().getY() + rect.getHeight();

        boolean onVerticalEdge = (collisionPoint.getX() == left_X || collisionPoint.getX() == right_X);
        boolean onHorizontalEdge = (collisionPoint.getY() == top_Y || collisionPoint.getY() == bottom_Y);

        if (onVerticalEdge && onHorizontalEdge){
            // Corner Collision
            return new Velocity(- currentVelocity.getDx(), - currentVelocity.getDy());
        }
        else if (onVerticalEdge && isBetween(collisionPoint.getY(), top_Y, bottom_Y))
        {
            // Left or Right border collision;
            return new Velocity(- currentVelocity.getDx(), currentVelocity.getDy());
        } else if ( onHorizontalEdge && isBetween(collisionPoint.getX(), left_X, right_X)){
            // Top or Bottom border collision;
            return new Velocity(currentVelocity.getDx(), - currentVelocity.getDy());
        }
        return currentVelocity;
    }

    private boolean isBetween(double val, double min, double max) {
        return val >= min && val <= max;
    }

    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillRectangle(
                (int) rect.getUpperLeft().getX(),
                (int) rect.getUpperLeft().getY(),
                (int) rect.getWidth(),
                (int) rect.getHeight()
        );
    }

    @Override
    public void timePassed() {

    }


    public static void main(String[] args) {

        // -- Init --
        GameEnvironment gameEnvironment = new GameEnvironment();
        // -- Borders --
        Rectangle leftRect = new Rectangle(new Point(0,0),20,600);
        Rectangle rightRect = new Rectangle(new Point(780,0),20,600);
        Rectangle topRect = new Rectangle(new Point(20,0),760,20);
        Rectangle bottomRect = new Rectangle(new Point(20,580),760,20);

        Block leftBorder = new Block(leftRect);
        Block rightBorder = new Block(rightRect);
        Block topBorder = new Block(topRect);
        Block bottomBorder = new Block(bottomRect);

        gameEnvironment.addCollidable(leftBorder);
        gameEnvironment.addCollidable(rightBorder);
        gameEnvironment.addCollidable(topBorder);
        gameEnvironment.addCollidable(bottomBorder);

        // -- Test Blocks --
        Rectangle randRect1 = new Rectangle(new Point(300,300),60,20);
        Rectangle randRect2 = new Rectangle(new Point(600,300),60,20);
        Rectangle randRect3 = new Rectangle(new Point(450,200),60,20);

        Block randBlock1 = new Block(randRect1);
        Block randBlock2 = new Block(randRect2);
        Block randBlock3 = new Block(randRect3);

        gameEnvironment.addCollidable(randBlock1);
        gameEnvironment.addCollidable(randBlock2);
        gameEnvironment.addCollidable(randBlock3);

        // -- Ball/s --
        Ball ball = new Ball(new Point( 300, 500), 15 ,Shape.get_rand_color());
        Random rand = new Random();
        double angle = rand.nextInt(360) + 1;
        Velocity velocity = Velocity.fromAngleAndRadius(angle, 15);
        ball.setVelocity(velocity);
        ball.setGameEnvironment(gameEnvironment);

        // The Engine Loop
        GUI gui = new GUI("Check Collidables", 800, 800);
        Sleeper sleeper = new Sleeper();

        while (true) {
            DrawSurface d = gui.getDrawSurface();
            // draw Borders
            leftBorder.drawOn(d);
            rightBorder.drawOn(d);
            topBorder.drawOn(d);
            bottomBorder.drawOn(d);

            // draw Obstacles
            randBlock1.drawOn(d);
            randBlock2.drawOn(d);
            randBlock3.drawOn(d);

            // draw ball
            ball.moveOneStep();
            ball.drawOn(d);

            gui.show(d);
            sleeper.sleepFor(50);  // wait for 50 milliseconds.
        }
    }
}
