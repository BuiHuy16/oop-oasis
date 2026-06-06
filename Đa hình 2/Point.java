import java.util.Objects;

public class Point {
    
    private double pointX;
    private double pointY;

    public Point(double pointX, double pointY) {
        this.pointX = pointX;
        this.pointY = pointY;
    }

    public double getPointX() {
        return pointX;
    }

    public void setPointX(double pointX) {
        this.pointX = pointX;
    }

    public double getPointY() {
        return pointY;
    }

    public void setPointY(double pointY) {
        this.pointY = pointY;
    }

    /**
     * tính khoảng cách.
     */
    public double distance(Point newPoint) {
        return Math.sqrt((pointX - newPoint.getPointX()) 
        * (pointX - newPoint.getPointX()) 
        + (pointY - newPoint.getPointY()) 
        * (pointY - newPoint.getPointY()));
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Point) {
            Point tmp = (Point) o;
            return (pointX == tmp.getPointX()) && (pointY == tmp.getPointY());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pointX, pointY);
    }

    @Override
    public String toString() {
        return "(" + pointX + "," + pointY + ")";
    }
}
