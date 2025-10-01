// Abstract Shape class which uses a Renderer to draw the shape
public abstract class Shape {
    protected Renderer renderer; // Reference to the rendering implementation

    // Constructor that accepts the rendering implementation
    public Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    // Abstract method to draw the shape
    public abstract void draw();
}
