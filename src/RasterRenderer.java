// Raster rendering implementation for drawing a circle
public class RasterRenderer implements Renderer {
    @Override
    public void renderCircle(int x, int y, int radius) {
        System.out.println("Drawing circle raster style at position (" + x + ", " + y + ") with radius " + radius);
    }
}
