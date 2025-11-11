package part4;

import part1.Line;
import part1.Point;

import java.util.ArrayList;
import java.util.List;

public class Rectangle {

    private Point upperLeft;
    private double width;
    private double height;

    private Line TopBorder;
    private Line BottomBorder;
    private Line LeftBorder;
    private Line RightBorder;

    // Create a new rectangle with location and width/height.
    public Rectangle(Point upperLeft, double width, double height){
        // Init the basic fields
        this.width = width;
        this.height = height;
        this.upperLeft = upperLeft;

        // Make borders for the triangle
        this.TopBorder = new Line(upperLeft, new Point(upperLeft.getX() + width, upperLeft.getY() ));
        this.BottomBorder = new Line(new Point(upperLeft.getX(), upperLeft.getY() + height ) , new Point(upperLeft.getX() + width, upperLeft.getY() + height ));
        this.LeftBorder = new Line( upperLeft, new Point(upperLeft.getX(), upperLeft.getY() + height));
        this.RightBorder = new Line( new Point(upperLeft.getX() + width, upperLeft.getY()), new Point(upperLeft.getX() + width, upperLeft.getY() + height));
    };

    // Return a (possibly empty) List of intersection points
    // with the specified line.
    public List<Point> intersectionPoints(Line line){
        List<Point> list = new ArrayList<>();
        if (TopBorder.isIntersecting(line))
            list.add(TopBorder.intersectionWith(line));
        if (BottomBorder.isIntersecting(line))
            list.add(BottomBorder.intersectionWith(line));
        if (LeftBorder.isIntersecting(line))
            list.add(LeftBorder.intersectionWith(line));
        if (RightBorder.isIntersecting(line))
            list.add(RightBorder.intersectionWith(line));
        return list;
    }

    // Return the width and height of the rectangle
    public double getWidth(){
        return width;
    }
    public double getHeight(){
        return height;
    }

    // Returns the upper-left point of the rectangle.
    public Point getUpperLeft(){
        return upperLeft;
    }
}
