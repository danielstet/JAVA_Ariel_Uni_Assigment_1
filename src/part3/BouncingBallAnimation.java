package part3;

import java.awt.*;
import part1.Point;

/**
 * The {@code BouncingBallAnimation} class provides a command-line interface
 * to animate a single {@link Ball} bouncing inside a GUI window.
 *
 * <p>The program expects exactly four integer arguments:</p>
 * <ol>
 *     <li>{@code p_x} - x-coordinate of the ball's starting position</li>
 *     <li>{@code p_y} - y-coordinate of the ball's starting position</li>
 *     <li>{@code angle} - initial angle of the ball's velocity (degrees)</li>
 *     <li>{@code speed} - magnitude of the ball's velocity</li>
 * </ol>
 *
 * <p>If the arguments are invalid or missing, the program throws a {@link RuntimeException}.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * java BouncingBallAnimation 100 100 45 10
 * }</pre>
 *
 * <p>This will create a black ball at position (100, 100) with a velocity of 10 units
 * at a 45-degree angle and animate it bouncing inside a GUI window.</p>
 *
 * @see Ball
 * @see Velocity
 * @see Point
 */
public class BouncingBallAnimation {

    /**
     * Main entry point of the program.
     *
     * @param args four integers specifying the starting position (x, y),
     *             angle, and speed of the ball's velocity
     * @throws RuntimeException if the arguments are invalid or missing
     */
    public static void main(String[] args) {
        int WIDTH = 600;
        int HEIGHT = 600;

        if (args.length == 4) {
            int p_x, p_y, angle, speed;
            final int RADIUS = 15;

            try {
                p_x = Integer.parseInt(args[0]);
                p_y = Integer.parseInt(args[1]);
                angle = Integer.parseInt(args[2]);
                speed = Integer.parseInt(args[3]);

            } catch (Error e) {
                throw new RuntimeException("During parsing the given arguments error has been thrown:\n"
                        + e.toString());
            }

            // Hardcoded Screen size Values
            p_x = Math.max(RADIUS, Math.min(p_x, WIDTH - RADIUS));
            p_y = Math.max(RADIUS, Math.min(p_y, HEIGHT - RADIUS));

            Ball ball = new Ball(new Point(p_x, p_y), RADIUS, Color.black);
            Velocity v = Velocity.fromAngleAndSpeed(angle, speed);
            ball.setVelocity(v);
            Ball.drawAnimation(ball);

        } else {
            throw new RuntimeException("4 Int Arguments Are required: p_x and p_y for starting point, "
                    + "angle and speed for Velocity of the ball");
        }
    }
}
