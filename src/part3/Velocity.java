package part3;

import part1.Point;

/**
 * The {@code Velocity} class specifies the change in position of an object
 * along the {@code x} and {@code y} axes. It is used to move {@link Ball}s
 * or other objects in animations.
 *
 * <p>Velocity can be defined directly via {@code dx} and {@code dy} components,
 * or calculated from an angle and speed/radius.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Velocity v = new Velocity(5, 3);
 * Point newPos = v.applyToPoint(oldPos);
 * }</pre>
 *
 * @see Ball
 * @see Point
 */
public class Velocity {
    private double dx, dy;

    /**
     * Constructs a {@code Velocity} with the given x and y components.
     *
     * @param dx change in x-axis
     * @param dy change in y-axis
     */
    public Velocity(double dx, double dy){
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Returns a {@code Velocity} object computed from a given angle (degrees)
     * and a radius, using a speed normalized according to the radius.
     *
     * <p>If the radius is above 50, the speed is fixed at {@link Ball#MIN_RADIUS} speed
     * (per task 3.3).</p>
     *
     * @param angle  angle in degrees
     * @param radius radius of the ball
     * @return Velocity object corresponding to the given angle and normalized speed
     */
    public static Velocity fromAngleAndRadius(double angle, double radius){
        final double MAX_VELOCITY = 35;
        final double MIN_VELOCITY = 2;
        final double MAX_RADIUS = Ball.MAX_RADIUS;
        final double MIN_RADIUS = Ball.MIN_RADIUS;


        // Normalize radius size
        Ball.normalize_radius(radius, (int) MAX_RADIUS, (int) MAX_RADIUS);

        // Convert angle to radians
        angle = Math.toRadians(angle);
        double k_slope = (MAX_VELOCITY - MIN_VELOCITY) / (MAX_RADIUS - MIN_RADIUS);
        double speed = MAX_VELOCITY - k_slope * (radius - MIN_RADIUS);

        // Task 3.3 requirement: if radius > 50, use minimum speed
        if (radius > 50){
            return Velocity.fromAngleAndSpeed(angle, MIN_VELOCITY);
        }

        return Velocity.fromAngleAndSpeed(angle, speed);
    }

    /**
     * Returns a {@code Velocity} object from a given angle (radians) and speed.
     *
     * @param angle angle in radians
     * @param speed speed magnitude
     * @return Velocity object with dx, dy components computed from angle and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = speed * Math.cos(angle);
        double dy = speed * Math.sin(angle);

        return new Velocity(dx, dy);
    }

    /** Returns the change in x-axis. */
    public double getDx() { return dx; }

    /** Returns the change in y-axis. */
    public double getDy() { return dy; }

    /** Sets the change in x-axis. */
    public void setDx(double dx) { this.dx = dx; }

    /** Sets the change in y-axis. */
    public void setDy(double dy) { this.dy = dy; }

    /**
     * Applies this velocity to a given point and returns a new point with
     * updated coordinates.
     *
     * @param p original {@link Point}
     * @return new {@link Point} with coordinates (x+dx, y+dy)
     */
    public Point applyToPoint(Point p){
        return new Point((int)(p.getX() + this.dx), (int)(p.getY() + this.dy));
    }
}
