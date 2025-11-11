package part3;

import biuoop.DrawSurface;
import part1.Point;
import java.awt.*;

/**
 * The {@code Frame} class represents a rectangular frame in a 2D plane.
 * A frame is defined by its top-left and bottom-right {@link Point}s, and a border color.
 *
 * <p>This class provides methods to:</p>
 * <ul>
 *     <li>Retrieve the top-left and bottom-right points.</li>
 *     <li>Retrieve the color of the frame.</li>
 *     <li>Draw the frame on a {@link DrawSurface}.</li>
 * </ul>
 *
 * <p>The frame can be drawn with a specified color, or a random color
 * if no color is provided at construction.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Point topLeft = new Point(50, 50);
 * Point bottomRight = new Point(400, 300);
 * Frame frame = new Frame(topLeft, bottomRight, Color.RED);
 * frame.drawOn(drawSurface);
 * }</pre>
 *
 * @see Point
 * @see DrawSurface
 */
public class Frame {

    /** Top-left corner of the frame */
    private final Point top_left;

    /** Bottom-right corner of the frame */
    private final Point bottom_right;

    /** Color of the frame */
    private final Color color;

    /**
     * Constructs a {@code Frame} with the given corners and color.
     *
     * @param top_left top-left corner of the frame
     * @param bottom_right bottom-right corner of the frame
     * @param color color of the frame
     */
    Frame(Point top_left, Point bottom_right, Color color) {
        this.top_left = top_left;
        this.bottom_right = bottom_right;
        this.color = color;
    }

    /**
     * Constructs a {@code Frame} with the given corners and a random color.
     *
     * @param top_left top-left corner of the frame
     * @param bottom_right bottom-right corner of the frame
     */
    Frame(Point top_left, Point bottom_right) {
        this.top_left = top_left;
        this.bottom_right = bottom_right;
        this.color = Shape.get_rand_color();
    }

    /**
     * Returns the top-left corner of the frame.
     *
     * @return the {@link Point} representing the top-left corner
     */
    public Point getTop_left() {
        return top_left;
    }

    /**
     * Returns the bottom-right corner of the frame.
     *
     * @return the {@link Point} representing the bottom-right corner
     */
    public Point getBottom_right() {
        return bottom_right;
    }

    /**
     * Returns the color of the frame.
     *
     * @return the {@link Color} of the frame
     */
    public Color getColor() {
        return color;
    }

    /**
     * Draws the frame as a filled rectangle on the given {@link DrawSurface}.
     *
     * @param surface the surface to draw the frame on
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(color);
        int width = (int) (bottom_right.getX() - top_left.getX());
        int height = (int) (bottom_right.getY() - top_left.getY());

        surface.fillRectangle(
                (int) top_left.getX(),
                (int) top_left.getY(),
                width,
                height
        );
    }
}
