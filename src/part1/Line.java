package part1;

import part4.Rectangle;

import java.util.List;


/**
 * The {@code Line} class represents a line segment in a 2D plane.
 * A line is defined by two points — a start point and an end point.
 *
 * <p>This class provides methods for calculating the line's length,
 * midpoint, equality, and intersection with other lines.</p>
 *
 * <h3>Mathematical Background (Intersection)</h3>
 * <p>Two line segments {@code AB} and {@code CD} are represented by parametric equations:</p>
 * <pre>{@code
 * A + t(B - A) = C + u(D - C)
 * }</pre>
 * <p>Solving for {@code t} and {@code u} gives:</p>
 * <pre>{@code
 * t = ((x1 - x3)(y3 - y4) - (y1 - y3)(x3 - x4)) / denom
 * u = ((x1 - x3)(y1 - y2) - (y1 - y3)(x1 - x2)) / denom
 * }</pre>
 * <p>where {@code denom = (x1 - x2)(y3 - y4) - (y1 - y2)(x3 - x4)}.</p>
 *
 * <p>If {@code denom = 0}, the lines are parallel or coincident.
 * The lines intersect if and only if both {@code t} and {@code u} are between 0 and 1 (inclusive),
 * meaning the intersection point lies within both segments.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Point p1 = new Point(0, 0);
 * Point p2 = new Point(4, 4);
 * Line line = new Line(p1, p2);
 * double len = line.length();          // 5.656...
 * Point mid = line.middle();           // (2, 2)
 * }</pre>
 *
 * @author
 */
public class Line {

    // fields
    private Point start, end;

    /**
     * Constructs a {@code Line} using two {@link Point} objects.
     *
     * @param start the start point of the line
     * @param end the end point of the line
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Constructs a {@code Line} from two coordinate pairs.
     *
     * @param x1 the x-coordinate of the start point
     * @param y1 the y-coordinate of the start point
     * @param x2 the x-coordinate of the end point
     * @param y2 the y-coordinate of the end point
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Returns the length of the line segment.
     *
     * @return the distance between the start and end points
     */
    public double length() {
        return this.start.distance(this.end);
    }

    /**
     * Returns the midpoint of the line segment.
     *
     * @return a {@link Point} representing the middle of the line
     */
    public Point middle() {
        double x1 = start.getX();
        double x2 = end.getX();
        double y1 = start.getY();
        double y2 = end.getY();

        double x3 = (x1 + x2) / 2;
        double y3 = (y1 + y2) / 2;

        return new Point(x3, y3);
    }

    /**
     * Returns the start point of the line.
     *
     * @return the start {@link Point}
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the end point of the line.
     *
     * @return the end {@link Point}
     */
    public Point end() {
        return this.end;
    }

    /**
     * Determines whether this line segment intersects with another line segment.
     *
     * <p>Lines that are parallel or coincident are considered non-intersecting.</p>
     *
     * @param other another {@code Line} to test intersection with
     * @return {@code true} if the two lines intersect, {@code false} otherwise
     */
    public boolean isIntersecting(Line other) {
        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();

        double x3 = other.start.getX();
        double y3 = other.start.getY();
        double x4 = other.end.getX();
        double y4 = other.end.getY();

        double denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);

        // Parallel or coincident
        if (denom == 0) {
            return false;
        }

        double t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denom;
        double u = ((x1 - x3) * (y1 - y2) - (y1 - y3) * (x1 - x2)) / denom;

        // Check if intersection lies within both line segments
        return (t >= 0 && t <= 1 && u >= 0 && u <= 1);
    }

    /**
     * Returns the intersection point between this line and another, if one exists.
     *
     * <p>If the lines are parallel or coincident, this method returns {@code null}.</p>
     *
     * @param other another {@code Line} to find the intersection point with
     * @return the intersection {@link Point}, or {@code null} if there is no intersection
     */
    public Point intersectionWith(Line other) {
        double x1 = this.start.getX();
        double y1 = this.start.getY();
        double x2 = this.end.getX();
        double y2 = this.end.getY();

        double x3 = other.start.getX();
        double y3 = other.start.getY();
        double x4 = other.end.getX();
        double y4 = other.end.getY();

        double denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);

        // Parallel or coincident
        if (denom == 0) {
            return null;
        }

        double t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denom;

        double x = x1 + t * (x2 - x1);
        double y = y1 + t * (y2 - y1);

        return new Point(x, y);
    }

    /**
     * Compares this line to another for equality.
     *
     * <p>Two lines are considered equal if they have the same start and end points,
     * regardless of their order (direction).</p>
     *
     * @param other the {@code Line} to compare to
     * @return {@code true} if the two lines are equal, {@code false} otherwise
     */
    public boolean equals(Line other) {
        boolean sameDirection = (this.start.getX() == other.start.getX() &&
                this.start.getY() == other.start.getY() &&
                this.end.getX() == other.end.getX() &&
                this.end.getY() == other.end.getY());

        boolean inverseDirection = (this.start.getX() == other.end.getX() &&
                this.start.getY() == other.end.getY() &&
                this.end.getX() == other.start.getX() &&
                this.end.getY() == other.start.getY());

        return (sameDirection || inverseDirection);
    }


    // If this line does not intersect with the rectangle, return null.
    // Otherwise, return the closest intersection point to the
    // start of the line.
    public Point closestIntersectionToStartOfLine(Rectangle rect){
        List<Point> list = rect.intersectionPoints(this);
        return list.stream().min((p1, p2) -> Double.compare(p1.distance(start), p2.distance(start)))
                .orElse(null);
    }
}
