package part1;

import part3.Frame;
import java.util.Random;
import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

/**
 * The {@code Point} class represents a point in a 2D Cartesian coordinate system.
 * Each point is defined by an {@code x} and {@code y} coordinate.
 *
 * <p>This class provides methods for calculating the distance between points,
 * checking equality, and generating random points within specified bounds or frames.</p>
 *
 * <h3>Mathematical Background</h3>
 * <p>The distance between two points {@code (x1, y1)} and {@code (x2, y2)} is calculated using
 * the Euclidean distance formula:</p>
 * <pre>{@code
 * distance = sqrt( (x1 - x2)^2 + (y1 - y2)^2 )
 * }</pre>
 *
 * <h3>Random Point Generation</h3>
 * <ul>
 *   <li>{@link #get_rand_point(int, int, double)} — Generates a random point within a
 *       rectangle of width {@code WIDTH} and height {@code HEIGHT}, ensuring that
 *       the point lies at least {@code radius} distance away from the borders.</li>
 *   <li>{@link #get_rand_point_in_frame(Frame, double)} — Similar to the above,
 *       but generates a random point inside a given {@link Frame} object.</li>
 * </ul>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Point a = new Point(0, 0);
 * Point b = new Point(3, 4);
 * double dist = a.distance(b);  // returns 5.0
 *
 * Point random = Point.get_rand_point(800, 600, 20);
 * }</pre>
 *
 * @see part3.Frame
 */
public class Point {

    // fields
    private double x, y;

    /**
     * Constructs a {@code Point} with the specified coordinates.
     *
     * @param x the x-coordinate of the point
     * @param y the y-coordinate of the point
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calculates the Euclidean distance between this point and another point.
     *
     * @param other the other {@code Point} to measure distance to
     * @return the distance between the two points
     */
    public double distance(Point other) {
        return sqrt(
                (pow((this.x - other.getX()), 2) + pow((this.y - other.getY()), 2))
        );
    }

    /**
     * Compares this point to another for equality.
     *
     * <p>Two points are considered equal if their x and y coordinates are exactly the same.</p>
     *
     * @param other the {@code Point} to compare to
     * @return {@code true} if both points have the same coordinates, {@code false} otherwise
     */
    public boolean equals(Point other) {
        return (this.x == other.x && this.y == other.y);
    }

    /**
     * Returns the x-coordinate of this point.
     *
     * @return the x value
     */
    public double getX() {
        return x;
    }

    /**
     * Returns the y-coordinate of this point.
     *
     * @return the y value
     */
    public double getY() {
        return y;
    }

    /**
     * Generates a random {@code Point} within a rectangular area defined by {@code WIDTH} and {@code HEIGHT}.
     * The point will be generated so that it remains within the boundaries defined by the given {@code radius}.
     *
     * <p>If the {@code radius} is too large to fit within the area (i.e., {@code 2 * radius >= WIDTH} or {@code HEIGHT}),
     * it is repeatedly divided by 2 until it fits.</p>
     *
     * @param WIDTH  the width of the rectangular area
     * @param HEIGHT the height of the rectangular area
     * @param radius the radius margin from the edges
     * @return a randomly generated {@code Point} within the area
     */
    public static Point get_rand_point(int WIDTH, int HEIGHT, double radius) {
        while (radius * 2 >= WIDTH || radius * 2 >= HEIGHT) {
            System.out.print("radius was too be big, dividing it by 2" + radius + "\n");
            radius = radius / 2;
        }

        Random rand = new Random();
        int px = rand.nextInt((int) radius + 1, (int) (WIDTH - radius - 1));
        int py = rand.nextInt((int) radius + 1, (int) (HEIGHT - radius - 1));
        return new Point(px, py);
    }

    /**
     * Generates a random {@code Point} within the boundaries of a given {@link Frame}.
     * The generated point will be inside the frame and at least {@code radius} units away from its edges.
     *
     * <p>If the {@code radius} is too large relative to the frame's size,
     * it is repeatedly divided by 2 until it fits.</p>
     *
     * @param frame  the {@link Frame} object defining the rectangular area
     * @param radius the radius margin from the frame's edges
     * @return a randomly generated {@code Point} inside the given frame
     */
    public static Point get_rand_point_in_frame(Frame frame, double radius) {
        int WIDTH = (int) (frame.getBottom_right().getX() - frame.getTop_left().getX());
        int HEIGHT = (int) (frame.getBottom_right().getY() - frame.getTop_left().getY());

        while (radius * 2 >= WIDTH || radius * 2 >= HEIGHT) {
            System.out.print("radius was too be big, dividing it by 2" + radius + "\n");
            radius = radius / 2;
        }

        Random rand = new Random();
        int px = rand.nextInt((int) (frame.getTop_left().getX() + radius + 1),
                (int) (frame.getBottom_right().getX() - radius - 1));
        int py = rand.nextInt((int) (frame.getTop_left().getY() + radius + 1),
                (int) (frame.getBottom_right().getY() - radius - 1));

        return new Point(px, py);
    }
}
