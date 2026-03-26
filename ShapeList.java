import java.util.ArrayList;

public class ShapeList {
    // A list to store objects of type Shape (and its subclasses)
    private ArrayList<Shape> listofShapes;

    // Constructor initializes the ArrayList
    public ShapeList() {
        this.listofShapes = new ArrayList<>();
    }

    // Adds a new shape to the list
    public void addShape(Shape s) {
        listofShapes.add(s);
        System.out.println("Shape added successfully.");
    }

    // Removes a shape at a specific position (index)
    public void removeShape(int pos) {
        // Checking if the position is valid to avoid IndexOutOfBoundsException
        if (pos >= 0 && pos < listofShapes.size()) {
            listofShapes.remove(pos);
            System.out.println("Shape at position " + pos + " removed.");
        } else {
            System.out.println("Invalid position!");
        }
    }

    // Retrieves a shape at a specific position
    public Shape getShape(int pos) {
        if (pos >= 0 && pos < listofShapes.size()) {
            return listofShapes.get(pos);
        } else {
            System.out.println("Invalid position!");
            return null;
        }
    }

    // Translates all shapes in the list by dx and dy using a basic loop
    public void translateShapes(int dx, int dy) {
        for (int i = 0; i < listofShapes.size(); i++) {
            Shape s = listofShapes.get(i);
            s.translate(dx, dy);
        }
        System.out.println("All shapes translated by dx: " + dx + ", dy: " + dy);
    }

    // Scales all shapes in the list using a basic loop
    public void scale(int factor, boolean sign) {
        for (int i = 0; i < listofShapes.size(); i++) {
            Shape s = listofShapes.get(i);
            s.scale(factor, sign);
        }
        System.out.println("All shapes scaled.");
    }

    // Displays the details of all shapes in the list
    public void display() {
        if (listofShapes.isEmpty()) {
            System.out.println("The list is empty.");
        } else {
            System.out.println("--- List of Shapes ---");
            // Iterating through the list and calling the display method of each shape
            for (int i = 0; i < listofShapes.size(); i++) {
                System.out.println("Index " + i + ": " + listofShapes.get(i).display());
            }
            System.out.println("----------------------");
        }
    }
}