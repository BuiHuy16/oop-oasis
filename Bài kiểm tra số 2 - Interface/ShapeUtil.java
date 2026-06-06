import java.util.List;

public class ShapeUtil {
    
    /**
     * get info.
     */
    public String printInfo(List<GeometricObject> shapes) {
        StringBuilder circleInfo = new StringBuilder("Circle:\n");
        StringBuilder triangleInfo = new StringBuilder("Triangle:\n");
        for (GeometricObject shape : shapes) {
            if (shape instanceof Circle) {
                circleInfo.append(shape.getInfo() + "\n");
            }
            if (shape instanceof Triangle) {
                triangleInfo.append(shape.getInfo() + "\n");
            }
        }
        return circleInfo.toString() + triangleInfo.toString();
    }
}
