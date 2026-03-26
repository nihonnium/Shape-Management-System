// Square class inherits from the abstract Shape class
public class Square extends Shape {
    private int side;

    // Constructor sets the coordinates and the side of the square
    public Square(Coordinates coord, int side) {
        // Calls the constructor of the superclass (Shape) with 4 sides
        super(4, coord);
        this.side = side;
    }

    // Calculates the area of the square
    public double getArea() {
        return side * side;
    }

    // Calculates the perimeter of the square
    public double getPerimeter() {
        return 4 * side;
    }

    // Scales the features of the square
    public void scale(int factor, boolean sign) {
        // Scale the position (coordinates)
        this.getCoordinates().scale(factor, sign);

        // Scale the side depending on the sign
        if (sign) {
            this.side *= factor;
        } else {
            if (factor != 0) {
                this.side /= factor;
            }
        }
    }

    // Returns specific details about the Square
    public String display() {
        return "Shape: Square | " + super.display() +
                " | Side: " + side +
                " | Area: " + getArea() + ", Perimeter: " + getPerimeter();
    }
}