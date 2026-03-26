// Triangle class inherits from the abstract Shape class
public class Triangle extends Shape {
    // p1 is inherited as the position from the Shape class. We need p2 and p3.
    private Coordinates p2;
    private Coordinates p3;

    // Constructor sets the 3 coordinates of the triangle
    public Triangle(Coordinates p1, Coordinates p2, Coordinates p3) {
        // A triangle has 3 sides, p1 is passed as the main position
        super(3, p1);
        this.p2 = p2;
        this.p3 = p3;
    }

    // Calculates the perimeter by getting the distance between the 3 points
    public double getPerimeter() {
        Coordinates p1 = this.getCoordinates();
        double sideA = p1.distance(p2);
        double sideB = p2.distance(p3);
        double sideC = p3.distance(p1);

        return sideA + sideB + sideC;
    }

    // Calculates the area using Heron's formula
    public double getArea() {
        Coordinates p1 = this.getCoordinates();
        double sideA = p1.distance(p2);
        double sideB = p2.distance(p3);
        double sideC = p3.distance(p1);

        // Semi-perimeter
        double s = (sideA + sideB + sideC) / 2.0;

        // Heron's formula: sqrt(s * (s - a) * (s - b) * (s - c))
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    // Moves all 3 points, not just the first one
    public void translate(int dx, int dy) {
        // Translate the first point using the superclass method
        super.translate(dx, dy);
        // Translate the other two points
        p2.translate(dx, dy);
        p3.translate(dx, dy);
    }

    // Scales all 3 points of the triangle
    public void scale(int factor, boolean sign) {
        // Scale the first point using the superclass method
        this.getCoordinates().scale(factor, sign);
        // Scale the other two points
        p2.scale(factor, sign);
        p3.scale(factor, sign);
    }

    // Returns specific details about the Triangle
    public String display() {
        return "Shape: Triangle | P1: " + this.getCoordinates().display() +
                " | P2: " + p2.display() + " | P3: " + p3.display() +
                " | Area: " + String.format("%.2f", getArea()) +
                ", Perimeter: " + String.format("%.2f", getPerimeter());
    }
}