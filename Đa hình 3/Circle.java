import java.awt.Graphics;
import java.util.Objects;

public class Circle extends Shape {
    
    protected Point center;
    protected double radius;

    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    /**
     * constructor.
     */
    public Circle(double radius, String color, boolean filled) {
        this.radius = radius;
        this.color = color;
        this.filled = filled;
    }

    /**
     * constructor.
     */
    public Circle(Point center, double radius, String color, boolean filled) {
        this.center = center;
        this.radius = radius;
        this.color = color;
        this.filled = filled;
    }

    public Point getCenter() {
        return center;
    }

    public void setCenter(Point center) {
        this.center = center;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle[center=" 
        + center.toString() 
        + ",radius=" 
        + radius 
        + ",color=" 
        + color 
        + ",filled=" 
        + filled + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(radius, center.getPointX(), 
        center.getPointY(), color, filled);
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Circle) {
            Circle tmp = (Circle) o;
            return (radius == tmp.radius) && (center.equals(tmp));
        }
        return false;
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.setColor(getColorFromString(color));
        graphics.fillOval((int) (center.getPointX() - radius), 
        (int) (center.getPointY() - radius), 
        (int) (radius * 2), 
        (int) (radius * 2));
    }
}
 