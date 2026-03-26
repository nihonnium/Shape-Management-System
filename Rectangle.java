// Rectangle class inherits from the abstract Shape class
public class Rectangle extends Shape {
    private int width;
    private int length;

    // Constructor sets the coordinates, width, and length of the rectangle
    public Rectangle(Coordinates coord, int width, int length) {
        // Calls the constructor of the superclass (Shape) with 4 sides
        super(4, coord);
        this.width = width;
        this.length = length;
    }

    // Calculates the area of the rectangle
    public double getArea() {
        return width * length;
    }

    // Calculates the perimeter of the rectangle
    public double getPerimeter() {
        return (2 * width) + (2 * length);
    }

    // Scales the features of the rectangle
    public void scale(int factor, boolean sign) {
        // Scale the position (coordinates)
        this.getCoordinates().scale(factor, sign);

        // Scale the width and length depending on the sign
        if (sign) {
            this.width *= factor;
            this.length *= factor;
        } else {
            if (factor != 0) {
                this.width /= factor;
                this.length /= factor;
            }
        }
    }

    // Returns specific details about the Rectangle
    public String display() {
        return "Shape: Rectangle | " + super.display() +
                " | Width: " + width + ", Length: " + length +
                " | Area: " + getArea() + ", Perimeter: " + getPerimeter();
    }
}
