package part3;

import java.awt.*;
import java.util.Random;

/**
 * The {@code Shape} class provides utility methods related to shapes,
 * currently including random color generation.
 *
 * <p>This class can be used to assign random colors to shapes, balls, or frames
 * in animations.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * Color randomColor = Shape.get_rand_color();
 * }</pre>
 */
public class Shape {

    /**
     * Returns a random {@link Color} from a predefined set of six colors:
     * BLACK, BLUE, GREEN, RED, YELLOW, and LIGHT_GRAY.
     *
     * @return a randomly selected {@link Color}
     */
    public static Color get_rand_color() {
        Random rand = new Random();
        int r = rand.nextInt(6);
        return switch (r) {
            case 1 -> Color.BLACK;
            case 2 -> Color.BLUE;
            case 3 -> Color.GREEN;
            case 4 -> Color.RED;
            case 5 -> Color.YELLOW;
            default -> Color.LIGHT_GRAY;
        };
    }

    public static Color get_color_by_row_num(int r) {
        return switch (r) {
            case 1 -> Color.BLACK;
            case 2 -> Color.BLUE;
            case 3 -> Color.GREEN;
            case 4 -> Color.RED;
            case 5 -> Color.YELLOW;
            default -> Color.LIGHT_GRAY;
        };
    }

    public static Color get_Black(){
        return Color.BLACK;
    }

    public static Color get_Blue(){
        return Color.BLUE;
    }

    public static Color get_Green(){
        return Color.GREEN;
    }

    public static Color get_Red(){
        return Color.RED;
    }

    public static Color get_Yellow(){
        return Color.YELLOW;
    }

    public static Color get_light_Gray(){
        return Color.LIGHT_GRAY;
    }
}
