package part3;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import java.awt.*;
import java.util.stream.Stream;

import part1.Line;
import part1.Point;
import part4.Block;
import part4.Collidable;
import part4.CollisionInfo;
import part4.GameEnvironment;
import part5.Sprite;

/**
 * The {@code Ball} class represents a moving ball in a 2D plane.
 * A ball has a center point, radius, color, velocity, and optionally a bounding {@link Frame}.
 *
 * <p>This class supports:</p>
 * <ul>
 *   <li>Drawing the ball on a {@link DrawSurface}.</li>
 *   <li>Moving the ball according to its {@link Velocity} and bouncing off edges.</li>
 *   <li>Generating random balls inside a screen or frame.</li>
 *   <li>Animating a ball in a simple GUI loop.</li>
 * </ul>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Ball ball = new Ball(new Point(100, 100), 20, Color.RED);
 * ball.setVelocity(5, 3);
 * ball.moveOneStep(400, 300); // moves the ball inside a 400x300 window
 * ball.drawOn(drawSurface);    // draws the ball
 * }</pre>
 */
public class Ball implements Sprite {

    /** Maximum allowed radius for a ball. */
    public static final int MAX_RADIUS = 60;

    /** Minimum allowed radius for a ball. */
    public static final int MIN_RADIUS = 1;

    private int radius;
    private Point center;
    private Color color;
    private Velocity velocity;

    private GameEnvironment gameEnvironment = null;

    /** Optional frame in which the ball is confined. */
    private Frame frame = null;

    /**
     * Constructs a {@code Ball} with a specified center, radius, and color.
     * Velocity is initialized to (0, 0).
     *
     * @param center the center {@link Point} of the ball
     * @param r      the radius of the ball
     * @param color  the color of the ball
     */
    public Ball(Point center, int r, Color color) {
        this.radius = r;
        this.center = center;
        this.color = color;
        this.velocity = new Velocity(0, 0);
    }

    /**
     * Constructs a {@code Ball} with given coordinates, radius, and color.
     * Velocity is initialized to (0, 0).
     *
     * @param x     x-coordinate of the center
     * @param y     y-coordinate of the center
     * @param r     radius of the ball
     * @param color color of the ball
     */
    public Ball(int x, int y, int r, Color color) {
        this.radius = r;
        this.center = new Point(x, y);
        this.color = color;
        this.velocity = new Velocity(0, 0);
    }

    /**
     * Constructs a {@code Ball} confined to a {@link Frame}.
     *
     * @param x     x-coordinate of the center
     * @param y     y-coordinate of the center
     * @param r     radius of the ball
     * @param color color of the ball
     * @param frame bounding frame for the ball
     */
    public Ball(int x, int y, int r, Color color, Frame frame) {
        this.radius = r;
        this.center = new Point(x, y);
        this.color = color;
        this.velocity = new Velocity(0, 0);
        this.frame = frame;
    }

    // ===================== Accessors =====================

    /** @return the x-coordinate of the ball's center */
    public int getX() {
        return (int) center.getX();
    }

    /** @return the y-coordinate of the ball's center */
    public int getY() {
        return (int) center.getY();
    }

    /** @return the area of the ball as size (π * radius²) */
    public int getSize() {
        return (int) (Math.PI * radius * radius);
    }

    /** @return the color of the ball */
    public Color getColor() {
        return color;
    }

    /** @return the bounding {@link Frame} of the ball, or null if none */
    public Frame getFrame() {
        return frame;
    }

    public GameEnvironment getGameEnvironment(){
        return this.gameEnvironment;
    }

    public void setGameEnvironment(GameEnvironment gameEnvironment) {this.gameEnvironment = gameEnvironment ;}

    /** Sets the bounding {@link Frame} of the ball */
    public void setFrame(Frame frame) {
        this.frame = frame;
    }

    // ===================== Drawing =====================

    /**
     * Draws the ball on the given {@link DrawSurface}.
     *
     * @param surface the surface to draw the ball on
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(color);
        surface.fillCircle((int) center.getX(), (int) center.getY(), radius);
    }

    @Override
    public void timePassed() {
        moveOneStep();
    }

    // ===================== Animation Helpers =====================

    /**
     * Animates a ball starting at a given point with specified velocity in a simple 200x200 GUI.
     *
     * @param start starting point
     * @param dx    horizontal velocity
     * @param dy    vertical velocity
     */
    static private void drawAnimation(Point start, double dx, double dy) {
        final int WIDTH = 200;
        final int HEIGHT = 200;

        GUI gui = new GUI("title", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();
        Ball ball = new Ball((int) start.getX(), (int) start.getY(), 30, Color.BLACK);
        ball.setVelocity(dx, dy);

        while (true) {
            ball.moveOneStep(WIDTH, HEIGHT);
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(100);
        }
    }

    /**
     * Animates a given {@link Ball} in a 600x600 GUI window.
     *
     * @param ball the ball to animate
     */
    static public void drawAnimation(Ball ball) {
        final int WIDTH = 600;
        final int HEIGHT = 600;

        GUI gui = new GUI("3.2", WIDTH, HEIGHT);
        Sleeper sleeper = new Sleeper();

        while (true) {
            ball.moveOneStep(WIDTH, HEIGHT);
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(50);
        }
    }

    // ===================== Velocity =====================

    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    public Velocity getVelocity() {
        return velocity;
    }

    // ===================== Movement =====================

    /**
     * Moves the ball one step, bouncing off the edges of a rectangular screen.
     *
     * @param screenWidth  width of the screen
     * @param screenHeight height of the screen
     */
    public void moveOneStep(int screenWidth, int screenHeight) {
        // (trajectory) a line from StartPoint to EndPoint where StratPoint is ball center
        // and EndPoint is: ball center + dx + dy of the velocity.
        Line trajectory = new Line(this.center, getVelocity().applyToPoint(this.center));

        // Check for collisions
        gameEnvironment = getGameEnvironment();
        CollisionInfo info = gameEnvironment.getClosestCollision(trajectory);

        // If there were no collision we get a null pointer
        boolean collisionHit = (info != null && info.collisionObject() != null);

        // Check the distance between collision point and ball
        if (collisionHit){
            // Activate Collide logic
            Collidable block = info.collisionObject();
            velocity = block.hit(info.collisionPoint(), getVelocity());
        }

        // Make Sure doesn't exit borders of game
        if (center.getX() + velocity.getDx() - radius < 0 ||
                center.getX() + velocity.getDx() + radius > screenWidth) {
            velocity.setDx(-velocity.getDx());
        }
        if (center.getY() + velocity.getDy() - radius < 0 ||
                center.getY() + velocity.getDy() + radius > screenHeight) {
            velocity.setDy(-velocity.getDy());
        }

        center = velocity.applyToPoint(center);
    }

    public void moveOneStep(){
        // (trajectory) a line from StartPoint to EndPoint where StratPoint is ball center
        // and EndPoint is: ball center + dx + dy of the velocity.
        Line trajectory = new Line(this.center, getVelocity().applyToPoint(this.center));

        double centerX_offset = ((getVelocity().getDx() / trajectory.length())* radius);
        double centerY_offset = ((getVelocity().getDy() / trajectory.length())* radius);
        Point centerTrajectory = new Point(this.center.getX() + centerX_offset, this.center.getY() + centerY_offset);

        // -- making two more trajectory forming a cylinder --
        // -- calculate dx and dy
        double leftX_offset = (- getVelocity().getDy() / trajectory.length()) * radius;
        double leftY_offset = (getVelocity().getDx() / trajectory.length()) * radius;
        Point leftTrajectory = new Point(this.center.getX() + leftX_offset, this.center.getY() + leftY_offset);

        double rightX_offest = (getVelocity().getDy() / trajectory.length()) * radius;
        double rightY_offset = ( - getVelocity().getDx() / trajectory.length()) * radius;
        Point rightTrajectory = new Point(this.center.getX() + rightX_offest, this.center.getY() + rightY_offset);

        // -- Left and Right (trajectory)
        Line center_trajectory = new Line(centerTrajectory, getVelocity().applyToPoint(centerTrajectory));
        Line left_trajectory = new Line(leftTrajectory, getVelocity().applyToPoint(leftTrajectory));
        Line right_trajectory = new Line(rightTrajectory, getVelocity().applyToPoint(rightTrajectory));

        // Check for collisions
        gameEnvironment = getGameEnvironment();

        CollisionInfo centerInfo = gameEnvironment.getClosestCollision(center_trajectory);
        CollisionInfo leftInfo = gameEnvironment.getClosestCollision(left_trajectory);
        CollisionInfo rightInfo = gameEnvironment.getClosestCollision(right_trajectory);

        CollisionInfo closesHit = Stream.of(centerInfo, leftInfo, rightInfo)
                .filter(c -> (c != null))
                .min((c1, c2) -> {
                    double res1 = this.center.distance(c1.collisionPoint());
                    double res2 = this.center.distance(c2.collisionPoint());
                    return Double.compare(res1, res2);
                }).orElse(null);

        // If there were no collision we get a null pointer
        boolean collisionHit = (closesHit != null && closesHit.collisionObject() != null);

        // Check the distance between collision point and ball
        if (collisionHit){
            boolean isCenterHit = (closesHit.equals(centerInfo));
            boolean isLeftHit = (closesHit.equals(leftInfo));
            boolean isRightHit = (closesHit.equals(rightInfo));

            // Activate Collide logic and reCenter
            if (isCenterHit) center = reCenter(closesHit, centerX_offset, centerY_offset);
            else if (isLeftHit) center = reCenter(closesHit, leftX_offset, leftY_offset);
            else center = reCenter(closesHit,rightX_offest, rightY_offset);

            // Update the Velocity
            Collidable block = closesHit.collisionObject();
            velocity = block.hit(closesHit.collisionPoint(), getVelocity());
        }else {
            center = velocity.applyToPoint(center);
        }
    }

    private Point reCenter(CollisionInfo closesHit, double offsetX, double offsetY){
        Point tmp = closesHit.collisionPoint();
        return new Point(tmp.getX() - offsetX - (0.1 * getVelocity().getDx()), tmp.getY() - offsetY - (0.5 * getVelocity().getDy()));
    }
//
//    public void moveOneStep() {
//        // 1. Calculate actual speed this frame
//        Line trajectory = new Line(this.center, getVelocity().applyToPoint(this.center));
//        double speed = trajectory.length();
//
//        // 2. Define Ray Length
//        // The ray must look ahead the full step (speed) PLUS the size of the ball (radius)
//        // This ensures we see walls before we touch them, even if moving slowly.
//        double rayLength = speed + radius;
//
//        // 3. Prepare Trajectory Lines (The "Sensors")
//        // We start them AT THE CENTER (or slightly offset for whiskers), and shoot them out.
//        // Center Ray
//        Line centerRay = new Line(this.center,
//                getVelocity().fromAngleAndSpeed(getVelocity().getAngle(), rayLength).applyToPoint(this.center));
//
//        // For whiskers, we calculate the start points like before...
//        // ... (Your existing Left/Right offset logic) ...
//        Line leftRay = new Line(leftStart,
//                getVelocity().fromAngleAndSpeed(getVelocity().getAngle(), rayLength).applyToPoint(leftStart));
//
//        Line rightRay = new Line(rightStart,
//                getVelocity().fromAngleAndSpeed(getVelocity().getAngle(), rayLength).applyToPoint(rightStart));
//
//        // 4. Find Closest Collision
//        // ... (Your existing Stream logic) ...
//        CollisionInfo closestHit = ...;
//
//        // 5. THE LOGIC CHECK
//        if (closestHit != null) {
//            // We see a wall! But is it close enough to hit THIS frame?
//
//            // Distance from center to the impact point
//            double distToCollision = this.center.distance(closestHit.collisionPoint());
//
//            // The "Gap" is the empty space between the ball's skin and the wall
//            // We use a tiny threshold (0.1) to avoid floating point errors
//            double gap = distToCollision - radius;
//
//            if (speed >= gap) {
//                // HIT! We can bridge the gap in this frame.
//
//                // 1. Move exactly to the collision point (minus the radius to keep ball outside)
//                // (Use your ReCenter logic here, passing the specific offset)
//                center = reCenter(closestHit, ...);
//
//                // 2. Bounce
//                velocity = closestHit.collisionObject().hit(closestHit.collisionPoint(), velocity);
//
//            } else {
//                // SEEN, BUT TOO FAR.
//                // We see the wall, but we won't reach it this frame.
//                // Just move normally.
//                center = velocity.applyToPoint(center);
//            }
//        } else {
//            // Path clear
//            center = velocity.applyToPoint(center);
//        }
//    }

    /**
     * Moves the ball one step, bouncing inside the given {@link Frame}.
     *
     * @param frame the frame to confine the ball
     */
    public void moveOneStep(Frame frame) {

        if (center.getX() + velocity.getDx() - radius < frame.getTop_left().getX() ||
                center.getX() + velocity.getDx() + radius > frame.getBottom_right().getX()) {
            velocity.setDx(-velocity.getDx());
        }

        if (center.getY() + velocity.getDy() - radius < frame.getTop_left().getY() ||
                center.getY() + velocity.getDy() + radius > frame.getBottom_right().getY()) {
            velocity.setDy(-velocity.getDy());
        }

        center = velocity.applyToPoint(center);
    }

    // ===================== Utility Methods =====================

    /**
     * Normalizes a radius to be within MIN_RADIUS and MAX_RADIUS bounds.
     *
     * @param radius     the radius to normalize
     * @param MIN_RADIUS minimum allowed radius
     * @param MAX_RADIUS maximum allowed radius
     * @return normalized radius
     */
    public static double normalize_radius(double radius, int MIN_RADIUS, int MAX_RADIUS) {
        if (radius < MIN_RADIUS) {
            radius = MIN_RADIUS;
        } else if (radius > MAX_RADIUS) {
            radius = MAX_RADIUS;
        }
        return radius;
    }

    /**
     * Generates a random {@link Ball} inside a screen of given width and height.
     *
     * @param radius radius of the ball
     * @param WIDTH  screen width
     * @param HEIGHT screen height
     * @return a new randomly generated {@link Ball}
     */
    public static Ball generate_random_ball(double radius, int WIDTH, int HEIGHT) {
        Color color = Shape.get_rand_color();
        Point point = Point.get_rand_point(WIDTH, HEIGHT, radius);
        return new Ball(point, (int) radius, color);
    }

    /**
     * Generates a random {@link Ball} confined inside a given {@link Frame}.
     *
     * @param radius radius of the ball
     * @param frame  frame in which the ball is confined
     * @return a new randomly generated {@link Ball}
     */
    public static Ball generate_random_ball_for_frame(double radius, Frame frame) {
        Color color = Shape.get_rand_color();
        Point point = Point.get_rand_point_in_frame(frame, radius);
        return new Ball(point, (int) radius, color);
    }

    // ===================== Main Method =====================

    /**
     * Main method for rendering a simple ball animation starting at (100,100)
     * with velocity (5,5).
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Point p1 = new Point(100, 100);
        drawAnimation(p1, 5, 5);
    }
}
