public class Coordinates {
    // x and y are both positive because the origin (0,0) is at the top left corner.
    private int x;
    private int y;

    // Constructor to initialize the coordinates
    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getter method for x
    public int getX() {
        return x;
    }

    // Getter method for y
    public int getY() {
        return y;
    }

    // Calculates the distance from this point to another point p
    public double distance(Coordinates p) {
        // Applying the distance formula
        double dx = this.x - p.getX();
        double dy = this.y - p.getY();
        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }

    // Adds the value of dx to the x coordinate, and dy to the y coordinate
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Multiplies or divides both x and y by the value of factor
    // depending on the value of sign (true for multiplication, false for division)
    public void scale(int factor, boolean sign) {
        if (sign) {
            this.x *= factor;
            this.y *= factor;
        } else {
            // Added a basic check to prevent division by zero errors
            if (factor != 0) {
                this.x /= factor;
                this.y /= factor;
            }
        }
    }

    // Returns the string "X = x, Y = y"
    public String display() {
        return "X = " + x + ", Y = " + y;
    }
}