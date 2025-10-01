// Main class where we create shapes and draw them
public class Main {
    public static void main(String[] args) {
        // Creating rendering implementations
        Renderer vectorRenderer = new VectorRenderer();
        Renderer rasterRenderer = new RasterRenderer();

        // Creating circles with different drawing methods
        Shape circle1 = new Circle(10, 20, 30, vectorRenderer); // Circle with vector rendering
        Shape circle2 = new Circle(40, 50, 60, rasterRenderer); // Circle with raster rendering

        // Drawing circles
        circle1.draw(); // Output: Drawing circle vector style at position (10, 20) with radius 30
        circle2.draw(); // Output: Drawing circle raster style at position (40, 50) with radius 60
    }
}
