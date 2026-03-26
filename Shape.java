// We make the class 'abstract' because we have methods (getArea, getPerimeter, scale)
// that must be explicitly defined by each specific shape subclass.
public abstract class Shape {
    private Coordinates position;
    private int sides;

    // Constructor sets the number of sides and the initial coordinates
    public Shape(int noofSides, Coordinates coord) {
        this.sides = noofSides;
        this.position = coord;
    }

    // Getter method for the coordinates
    public Coordinates getCoordinates() {
        return this.position;
    }

    // Getter method for the number of sides
    public int getSides() {
        return this.sides;
    }

    // Setter method for the coordinates
    public void setCoordinates(Coordinates newcoord) {
        this.position = newcoord;
    }

    // The translate method inherited from the Shape class for the majority of the classes.
    // It simply translates the position by calling the equivalent method from Coordinates.
    public void translate(int dx, int dy) {
        this.position.translate(dx, dy);
    }

    // Abstract methods to be overridden in the subclasses
    // Every shape has a different way to scale, calculate area, and calculate perimeter.
    public abstract void scale(int factor, boolean sign);
    public abstract double getArea();
    public abstract double getPerimeter();

    // Display method to be overridden or extended by subclasses
    public String display() {
        return "Position: " + position.display() + ", Sides: " + sides;
    }
}