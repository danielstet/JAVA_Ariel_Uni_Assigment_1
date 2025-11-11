package part3;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;

import java.util.Random;
import part1.Point;
import part4.GameEnvironment;

/**
 * The {@code MultipleBouncingBallsAnimation} class provides a way to animate
 * multiple {@link Ball}s bouncing simultaneously inside a rectangular screen.
 *
 * <p>The program reads ball sizes from command-line arguments, generates random
 * positions and velocities for each ball, and animates them using a simple GUI loop.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * java MultipleBouncingBallsAnimation 10 15 20
 * }</pre>
 * This will generate three balls with radii 10, 15, and 20, each moving with a random velocity.
 *
 * @see Ball
 * @see Velocity
 * @see Point
 */
public class MultipleBouncingBallsAnimation {

    /**
     * Animates multiple balls bouncing in a screen of given width and height.
     *
     * @param balls  array of {@link Ball} objects to animate
     * @param WIDTH  width of the animation screen
     * @param HEIGHT height of the animation screen
     */
    static public void drawManyBallsAnimation(Ball[] balls, int WIDTH, int HEIGHT) {
        GUI gui = new GUI("3.3", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();


        while (true) {
            DrawSurface d = gui.getDrawSurface();
            for (Ball ball : balls) {
                ball.moveOneStep(WIDTH, HEIGHT);
                ball.drawOn(d);
            }
            gui.show(d);
            sleeper.sleepFor(50);  // wait for 50 milliseconds.
        }
    }

    /**
     * Main method that reads command-line arguments as ball sizes,
     * generates random balls with corresponding velocities, and animates them.
     *
     * <p>Arguments are expected as doubles representing the radius of each ball.
     * Radii are normalized to be within {@link Ball#MIN_RADIUS} and {@link Ball#MAX_RADIUS}.</p>
     *
     * @param args array of ball sizes (radius) as string arguments
     * @throws RuntimeException if parsing fails or an error occurs during ball creation
     */
    public static void main(String[] args) {
        // Screen borders
        final int WIDTH = 800;
        final int HEIGHT = 800;

        double[] sizes = new double[args.length];
        Ball[] balls = new Ball[args.length];

        try {
            Random rand = new Random();
            for (int i = 0; i < args.length; i++) {
                // parse user args
                sizes[i] = Double.parseDouble(args[i]);
                // Normalize the radius to be in range of 1 to 60
                sizes[i] = Ball.normalize_radius(sizes[i], Ball.MIN_RADIUS, Ball.MAX_RADIUS);
                // generate balls
                balls[i] = Ball.generate_random_ball(sizes[i], WIDTH, HEIGHT);
                // generate random angle between 1 to 360
                double angle = rand.nextInt(360) + 1;
                // calculate the ball velocity according to its size
                Velocity velocity = Velocity.fromAngleAndRadius(angle, sizes[i]);
                // set the ball velocity
                balls[i].setVelocity(velocity);
            }
            drawManyBallsAnimation(balls, WIDTH, HEIGHT);
        } catch (Error e) {
            throw new RuntimeException("Error was thrown during parsing \n"
                    + "Error : " + e.toString()
            );
        }
    }
}
