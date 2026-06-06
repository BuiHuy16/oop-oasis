import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JPanel;
import java.awt.Graphics;


public class Layer extends JPanel {
    
    private List<Shape> shapes;

    public Layer() {
        shapes = new ArrayList<>();
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    /**
     * delete all circles.
     */
    public void removeCircles() {
        int j = 0;
        while (j < shapes.size()) {
            if (shapes.get(j) instanceof Circle) {
                shapes.remove(j);
            } else {
                j++;
            }
        }
    }

    /**
     * lấy thông tin.
     */
    public String getInfo() {
        StringBuilder res = new StringBuilder();
        res.append("Layer of crazy shapes:\n");
        for (int i = 0; i < shapes.size(); i++) {
            res.append(shapes.get(i).toString() + "\n");
        }
        return res.toString();
    }

    /**
     * loại bỏ sự trùng lặp.
     */
    public void removeDuplicates() {
        Set<Integer> se = new HashSet<>();
        int i = 0;
        while (i < shapes.size()) {
            if (se.contains(shapes.get(i).hashCode())) {
                shapes.remove(i);
            }   else {
                se.add(shapes.get(i).hashCode());
                i++;
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < shapes.size(); i++) {
            shapes.get(i).draw(g);
        }
    }
}
