import java.awt.Graphics;
import java.util.Objects;

public class Square extends Rectangle {
    
    public Square() {
    }

    public Square(double side) {
        this.width = side;
        this.length = side;
    }

    /**
     * constructor.
     */
    public Square(double side, String color, boolean filled) {
        this.width = side;
        this.length = side;
        this.color = color;
        this.filled = filled;
    }

    /**
     * constructor.
     */
    public Square(Point topLeft, double side, String color, boolean filled) {
        this.topLeft = topLeft;
        this.width = side;
        this.length = side;
        this.color = color;
        this.filled = filled;
    }

    public double getSide() {
        return width;
    }

    public void setSide(double side) {
        this.width = side;
        this.length = side;
    }

    @Override
    public void setWidth(double side) {
        this.width = side;
        this.length = side;
    }

    @Override
    public void setLength(double side) {
        this.width = side;
        this.length = side;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Square) {
            Square tmp = (Square) o;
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
        return "Square[topLeft=" 
        + topLeft.toString() + ",side=" 
        + getSide() 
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
 