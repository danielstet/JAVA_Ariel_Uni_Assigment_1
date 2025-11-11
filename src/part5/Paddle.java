package part5;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import part1.Line;
import part1.Point;
import part3.Shape;
import part3.Velocity;
import part4.Collidable;
import part4.Rectangle;

public class Paddle implements Sprite, Collidable {
    private biuoop.KeyboardSensor keyboard;
    private Rectangle rectangle;
    private int REGION_WIDTH;

    public Paddle(GUI gui){
        this.keyboard = gui.getKeyboardSensor();
        this.rectangle = new Rectangle(new Point(300, 500), 160, 20);
        REGION_WIDTH = 160 / 5;
    }

    public void moveLeft(){
        if (rectangle.getUpperLeft().getX() - 5 <= 20){
            this.rectangle = new Rectangle(new Point(21, rectangle.getUpperLeft().getY())
                    ,rectangle.getWidth(), rectangle.getHeight());
            return;
        }

        this.rectangle = new Rectangle(new Point(rectangle.getUpperLeft().getX() - 5, rectangle.getUpperLeft().getY())
                ,rectangle.getWidth(), rectangle.getHeight());
    }
    public void moveRight(){
        if (rectangle.getUpperLeft().getX() + 5 >= 700){
            this.rectangle = new Rectangle(new Point(699, rectangle.getUpperLeft().getY())
                    ,rectangle.getWidth(), rectangle.getHeight());
            return;
        }

        this.rectangle = new Rectangle(new Point(rectangle.getUpperLeft().getX() + 5, rectangle.getUpperLeft().getY())
                ,rectangle.getWidth(), rectangle.getHeight());
    }

    // Sprite
    public void timePassed(){
        if (keyboard.isPressed("a") || (keyboard.isPressed(KeyboardSensor.LEFT_KEY))) {
            moveLeft();
        } else if (keyboard.isPressed("d") || (keyboard.isPressed(KeyboardSensor.RIGHT_KEY))) {
            moveRight();
        }
    }

    public void drawOn(DrawSurface d){
        d.setColor(Shape.get_light_Gray());
        d.fillRectangle((int) this.rectangle.getUpperLeft().getX(),(int) rectangle.getUpperLeft().getY()
        ,(int) rectangle.getWidth(),(int) rectangle.getHeight());
    }

    // Collidable
    public Rectangle getCollisionRectangle(){
        return this.rectangle;
    }

    public Velocity hit(Point collisionPoint, Velocity currentVelocity){
        int region = (int) (collisionPoint.getX() - rectangle.getUpperLeft().getX()) / REGION_WIDTH;
        double speed = Math.sqrt(currentVelocity.getDx()*currentVelocity.getDx() + currentVelocity.getDy()*currentVelocity.getDy());
        // double angle = Math.atan2(currentVelocity.getDy(), currentVelocity.getDx());
        switch (region) {
            case 0:
                // -60 degrees
                currentVelocity = Velocity.fromAngleAndSpeed( Math.toRadians(300 - 90),speed);
                return  currentVelocity;
            case 1:
                // -30 degree
                currentVelocity = Velocity.fromAngleAndSpeed( Math.toRadians(330 - 90),speed);
                return  currentVelocity;
            case 2:
                // 0 degrees
                currentVelocity.setDy(-currentVelocity.getDy());
                return  currentVelocity;
            case 3:
                // 30 degrees
                currentVelocity = Velocity.fromAngleAndSpeed( Math.toRadians(30 -90),speed);
                return  currentVelocity;
            default:
                // 60 degrees
                currentVelocity = Velocity.fromAngleAndSpeed( Math.toRadians(60 -90),speed);
                return  currentVelocity;
        }
    }

    // Add this paddle to the game.
    public void addToGame(Game g){
        g.addCollidable(this);
        g.addSprite(this);
    }
}
