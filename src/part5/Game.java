package part5;

import biuoop.DrawSurface;
import part4.Block;
import part4.Collidable;
import part4.GameEnvironment;

import biuoop.GUI;
import biuoop.Sleeper;
import part1.Point;
import part3.Ball;
import part3.Shape;
import part3.Velocity;
import part4.Rectangle;
import part5.Sprite;

import java.util.Random;

public class Game {
        private final SpriteCollection sprites;
        private final GameEnvironment environment;

        private final GUI gui;
        private final Sleeper sleeper;

        final int BLOCKS_PER_ROW = 10;
        final int ROWS = 5;

        public Game(){
            this.sprites = new SpriteCollection();
            this.environment = new GameEnvironment();
            this.gui = new GUI("OOP - IS FUN", 800, 600);
            this.sleeper = new Sleeper();
        }

        public void addCollidable(Collidable c){
            environment.addCollidable(c);
        }
        public void addSprite(Sprite s){
            sprites.addSprite(s);
        }



        // Initialize a new game: create the Blocks and Ball (and Paddle)
        // and add them to the game.
        public void initialize(){
            // -- Borders --
            Rectangle leftRect = new Rectangle(new Point(0,0),20,600);
            Rectangle rightRect = new Rectangle(new Point(780,0),20,600);
            Rectangle topRect = new Rectangle(new Point(20,0),760,20);
            Rectangle bottomRect = new Rectangle(new Point(20,580),760,20);

            Block leftBorder = new Block(leftRect, Shape.get_light_Gray());
            Block rightBorder = new Block(rightRect, Shape.get_light_Gray());
            Block topBorder = new Block(topRect, Shape.get_light_Gray());
            Block bottomBorder = new Block(bottomRect, Shape.get_light_Gray());

            environment.addCollidable(leftBorder);
            environment.addCollidable(rightBorder);
            environment.addCollidable(topBorder);
            environment.addCollidable(bottomBorder);
            sprites.addSprite(leftBorder);
            sprites.addSprite(rightBorder);
            sprites.addSprite(topBorder);
            sprites.addSprite(bottomBorder);

            // -- Blocks --
            for (int r = 0; r < ROWS; r ++){
                for (int i = 0; i < BLOCKS_PER_ROW - 4 - r; i++){
                    Rectangle rect = new Rectangle(new Point(720 - (i * 70), 100 + (r * 30)), 60, 20);
                    Block border = new Block(rect, Shape.get_color_by_row_num(r));
                    environment.addCollidable(border);
                    sprites.addSprite(border);
                }
            }

            // -- Ball/s --
            Ball ball = new Ball(new Point( 300, 500), 15 ,Shape.get_rand_color());
            Ball ball2 = new Ball(new Point( 300, 500), 35 ,Shape.get_rand_color());
            Random rand = new Random();
            double angle = rand.nextInt(360) + 1;
            Velocity velocity = Velocity.fromAngleAndRadius(angle, 15);
            ball.setVelocity(velocity);
            ball.setGameEnvironment(environment);
            sprites.addSprite(ball);
            angle = rand.nextInt(360) + 1;
            velocity = Velocity.fromAngleAndRadius(angle, 15);
            ball2.setVelocity(velocity);
            ball2.setGameEnvironment(environment);
            sprites.addSprite(ball2);

            // -- Paddle --

            Paddle paddle = new Paddle(gui);
            environment.addCollidable(paddle);
            sprites.addSprite(paddle);

        }

        // Run the game -- start the animation loop.
        public void run(){
            initialize();

            int framesPerSecond = 60;
            int millisecondsPerFrame = 1000 / framesPerSecond;
            while (true) {
                long startTime = System.currentTimeMillis(); // timing

                DrawSurface d = gui.getDrawSurface();
                this.sprites.drawAllOn(d);
                gui.show(d);
                this.sprites.notifyAllTimePassed();

                // timing
                long usedTime = System.currentTimeMillis() - startTime;
                long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
                if (milliSecondLeftToSleep > 0) {
                    sleeper.sleepFor(milliSecondLeftToSleep);
                }
            }
        }

        public static void main(String[] args) {
            Game game = new Game();
            game.run();
        }
}
