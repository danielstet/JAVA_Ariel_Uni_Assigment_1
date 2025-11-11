package part3;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import part1.Point;

import java.awt.*;
import java.util.Random;

/**
 * The {@code MultipleFramesBouncingBallsAnimation} class provides an animation
 * of multiple {@link Ball}s bouncing inside multiple {@link Frame}s simultaneously.
 *
 * <p>The program reads ball sizes from command-line arguments, generates random
 * positions and velocities for each ball within its assigned frame, and animates
 * all balls along with their frames in a GUI window.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * java MultipleFramesBouncingBallsAnimation 10 15 20 25
 * }</pre>
 * This will generate four balls: the first half inside the first frame and the second
 * half inside the second frame, each with random initial velocities.
 *
 * @see Ball
 * @see Velocity
 * @see Frame
 * @see Point
 */
public class MultipleFramesBouncingBallsAnimation {

    /**
     * Animates multiple balls bouncing inside their respective frames.
     *
     * @param balls  array of {@link Ball} objects to animate
     * @param WIDTH  width of the animation screen
     * @param HEIGHT height of the animation screen
     */
    static public void drawManyBallsAnimationWithFrames(Ball[] balls, int WIDTH, int HEIGHT) {
        GUI gui = new GUI("3.4", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();

        while (true) {
            DrawSurface d = gui.getDrawSurface();
            // Draw the frames
            Frame frame1 = balls[0].getFrame();
            frame1.drawOn(d);
            Frame frame2 = balls[balls.length - 1].getFrame();
            frame2.drawOn(d);

            // Draw and move the balls within their frames
            for (Ball ball : balls) {
                ball.moveOneStep(ball.getFrame());
                ball.drawOn(d);
            }

            gui.show(d);
            sleeper.sleepFor(50);  // wait for 50 milliseconds
        }
    }

    /**
     * Main method that reads command-line arguments as ball sizes,
     * assigns each ball to a frame, generates random positions and velocities,
     * and starts the animation.
     *
     * <p>Arguments are expected as doubles representing the radius of each ball.
     * Radii are normalized to be within {@link Ball#MIN_RADIUS} and {@link Ball#MAX_RADIUS}.</p>
     *
     * <p>The first half of balls are placed in the first frame, and the second half
     * in the second frame.</p>
     *
     * @param args array of ball sizes (radius) as string arguments
     * @throws RuntimeException if parsing fails or an error occurs during ball creation
     */
    public static void main(String[] args) {
        final int WIDTH = 1080;
        final int HEIGHT = 720;

        double[] sizes = new double[args.length];
        Ball[] balls = new Ball[args.length];

        try {
            Random rand = new Random();
            // First frame
            for (int i = 0; i < args.length / 2; i++) {
                sizes[i] = Double.parseDouble(args[i]);
                sizes[i] = Ball.normalize_radius(sizes[i], Ball.MIN_RADIUS, Ball.MAX_RADIUS);

                Frame frame1 = new Frame(new Point(50, 50), new Point(500, 500), Color.gray);
                balls[i] = Ball.generate_random_ball_for_frame(sizes[i], frame1);

                double angle = rand.nextInt(360) + 1;
                Velocity velocity = Velocity.fromAngleAndRadius(angle, sizes[i]);
                balls[i].setVelocity(velocity);
                balls[i].setFrame(frame1);
            }

            // Second frame
            for (int i = args.length / 2; i < args.length; i++) {
                sizes[i] = Double.parseDouble(args[i]);
                sizes[i] = Ball.normalize_radius(sizes[i], Ball.MIN_RADIUS, Ball.MAX_RADIUS);

                Frame frame2 = new Frame(new Point(450, 450), new Point(600, 600), Color.yellow);
                balls[i] = Ball.generate_random_ball_for_frame(sizes[i], frame2);

                double angle = rand.nextInt(360) + 1;
                Velocity velocity = Velocity.fromAngleAndRadius(angle, sizes[i]);
                balls[i].setVelocity(velocity);
                balls[i].setFrame(frame2);
            }

            drawManyBallsAnimationWithFrames(balls, WIDTH, HEIGHT);
        } catch (Error e) {
            throw new RuntimeException("Error was thrown during parsing \n" +
                    "Error : " + e.toString()
            );
        }
    }
}
