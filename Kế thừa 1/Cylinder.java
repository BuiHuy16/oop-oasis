public class Cylinder extends Circle {

    private double height;

    /**
     * constructor.
     */
    public Cylinder() {
        super();
    }

    public Cylinder(double height) {
        super();
        this.height = height;
    }

    public Cylinder(double height, double radius) {
        super(radius);
        this.height = height;
    }

    public Cylinder(double height, double radius, String color) {
        super(radius, color);
        this.height = height;
    }

    /**
     * ham get, set.
     * @return
     */
    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    /**
     * tinh the tich hinh tru.
     */
    public double getVolume() {
        return super.getArea() * height;
    }

    /**
     * hien thi.
     */
    @Override
    public String toString() {
        return "Cylinder[" + super.toString() + ",height=" + height + "]";
    }

    /**
     * tinh dien tich toan phan.
     */
    @Override
    public double getArea() {
        double day = super.getArea();
        double xq = 2 * PI * getRadius() * height;
        return 2 * day + xq;
    }
}
