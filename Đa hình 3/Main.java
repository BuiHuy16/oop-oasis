import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(new Point(150, 150), 20, "RED", true);
        Layer layer = new Layer();
        layer.addShape(c);
        JFrame frame = new JFrame("Demo paintComponent");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        frame.add(layer);
        frame.setVisible(true);
    }
}
