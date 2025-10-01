// Vector rendering implementation for drawing a circle
public class VectorRenderer implements Renderer {
    @Override
    public void renderCircle(int x, int y, int radius) {
        System.out.println("Drawing circle vector style at position (" + x + ", " + y + ") with radius " + radius);
    }
}
