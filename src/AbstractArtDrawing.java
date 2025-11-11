import biuoop.DrawSurface;
import biuoop.GUI;
import part1.Line;
import part1.Point;

import java.awt.Color;
import java.util.Random;

/**
 * The {@code AbstractArtDrawing} class demonstrates generating and drawing
 * random lines in a GUI window. It highlights line midpoints in blue and
 * intersections between lines in red.
 *
 * <p>This class uses the {@link Line} and {@link Point} classes from {@code part1}
 * and the {@code biuoop} library for GUI drawing.</p>
 *
 * <h3>Features:</h3>
 * <ul>
 *   <li>Generates a fixed number of random lines in a window.</li>
 *   <li>Draws each line in black.</li>
 *   <li>Draws the midpoint of each line as a blue circle.</li>
 *   <li>Detects intersections between lines and draws them as red circles.</li>
 * </ul>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * java AbstractArtDrawing
 * }</pre>
 *
 * <p>The {@code main} method creates an instance and invokes the {@link #drawLines()} method.</p>
 */
public class AbstractArtDrawing {

    /** Radius of the circles representing midpoints and intersections. */
    private final int RADIUS = 3;

    /**
     * Generates and draws random lines, their midpoints, and intersections
     * in a GUI window of size 400x300 pixels.
     */
    public void drawLines() {
        Random rand = new Random(); // create a random-number generator

        // Create a window with title "Draw Lines" of size 400x300
        GUI gui = new GUI("Draw Lines", 400, 300);
        DrawSurface d = gui.getDrawSurface();

        // Number of lines to generate
        int NUM_OF_LINES = 10;
        Line[] lines = new Line[NUM_OF_LINES];

        for (int i = 0; i < NUM_OF_LINES; i++) {
            Line line = generateRandomLine(rand);
            drawMidPoint(line, d);           // draw midpoint in blue
            drawLine(line, d);                // draw line in black
            lines[i] = line;
            drawIntersection(lines, line, d, i); // draw intersections in red
        }

        gui.show(d); // display the drawing
    }

    /**
     * Generates a random {@link Line} within the 400x300 window.
     *
     * @param rand the random number generator to use
     * @return a randomly generated {@link Line}
     */
    Line generateRandomLine(Random rand) {
        int x1 = rand.nextInt(400) + 1; // x-coordinate start
        int y1 = rand.nextInt(300) + 1; // y-coordinate start
        int x2 = rand.nextInt(400) + 1; // x-coordinate end
        int y2 = rand.nextInt(300) + 1; // y-coordinate end
        return new Line(x1, y1, x2, y2);
    }

    /**
     * Draws the midpoint of a line as a blue circle on the {@link DrawSurface}.
     *
     * @param l the {@link Line} whose midpoint is drawn
     * @param d the {@link DrawSurface} to draw on
     */
    void drawMidPoint(Line l, DrawSurface d) {
        d.setColor(Color.BLUE);
        Point middle = l.middle();
        d.fillCircle((int) middle.getX(), (int) middle.getY(), RADIUS);
    }

    /**
     * Draws a line in black on the {@link DrawSurface}.
     *
     * @param l the {@link Line} to draw
     * @param d the {@link DrawSurface} to draw on
     */
    void drawLine(Line l, DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawLine((int) l.start().getX(), (int) l.start().getY(),
                (int) l.end().getX(), (int) l.end().getY());
    }

    /**
     * Checks for intersections between the current line and previous lines,
     * and draws each intersection as a red circle on the {@link DrawSurface}.
     *
     * @param lines     array of previously drawn lines
     * @param curr_line the current {@link Line} to check intersections for
     * @param d         the {@link DrawSurface} to draw on
     * @param MAX       the number of previous lines to check (current index)
     */
    void drawIntersection(Line[] lines, Line curr_line, DrawSurface d, int MAX) {
        for (int i = 0; i < MAX; i++) {
            if (!curr_line.equals(lines[i])) {
                if (curr_line.isIntersecting(lines[i])) {
                    Point p = curr_line.intersectionWith(lines[i]);
                    d.setColor(Color.RED);
                    d.fillCircle((int) p.getX(), (int) p.getY(), RADIUS);
                }
            }
        }
    }

    /**
     * The main method launches the AbstractArtDrawing program.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        AbstractArtDrawing example = new AbstractArtDrawing();
        example.drawLines();
    }
}
