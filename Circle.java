// Circle class inherits from the abstract Shape class
public class Circle extends Shape {
    private int radius;

    // Constructor sets the coordinates and the radius of the circle
    public Circle(Coordinates coord, int radius) {
        // A circle is generally considered to have 0 sides in this context
        super(0, coord);
        this.radius = radius;
    }

    // Calculates the area of the circle using Math.PI
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Calculates the perimeter (circumference) of the circle
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    // Scales the position and the radius
    public void scale(int factor, boolean sign) {
        // Scale the position (coordinates)
        this.getCoordinates().scale(factor, sign);

        // Scale the radius depending on the sign
        if (sign) {
            this.radius *= factor;
        } else {
            if (factor != 0) {
                this.radius /= factor;
            }
        }
    }

    // Returns specific details about the Circle
    public String display() {
        return "Shape: Circle | " + super.display() +
                " | Radius: " + radius +
                " | Area: " + String.format("%.2f", getArea()) +
                ", Perimeter: " + String.format("%.2f", getPerimeter());
    }
}