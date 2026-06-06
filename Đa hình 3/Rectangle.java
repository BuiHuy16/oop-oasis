import java.awt.Graphics;
import java.util.Objects;

public class Rectangle extends Shape {

    protected Point topLeft;
    protected double width;
    protected double length;

    public Rectangle() {
    }

    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    /**
     * constructor.
     */
    public Rectangle(double width, double length, String color, boolean filled) {
        this.width = width;
        this.length = length;
        this.color = color;
        this.filled = filled;
    }

    /**
     * constructor.
     */
    public Rectangle(Point topLeft, double width, double length, String color, boolean filled) {
        this.topLeft = topLeft;
        this.width = width;
        this.length = length;
        this.color = color;
        this.filled = filled;
    }

    public Point getTopLeft() {
        return topLeft;
    }

    public void setTopLeft(Point topLeft) {
        this.topLeft = topLeft;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + length);
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Rectangle) {
            Rectangle tmp = (Rectangle) o;
            return (width == tmp.width) && (length == tmp.length) && (topLeft.equals(tmp));
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, length, topLeft.getPointX(), 
        topLeft.getPointY(), color, filled);
    }

    @Override
    public String toString() {
        return "Rectangle[topLeft=" + topLeft.toString() 
        + ",width=" 
        + width + ",length=" 
        + length 
        + ",color=" 
        + color 
        + ",filled=" 
        + filled + "]";
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.setColor(getColorFromString(color));
        graphics.fillRect((int) topLeft.getPointX(), 
        (int) topLeft.getPointY(), 
        (int) width, 
        (int) length);
    }
} 