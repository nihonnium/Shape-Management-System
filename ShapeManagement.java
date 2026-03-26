import java.util.Scanner;

public class ShapeManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShapeList shapeList = new ShapeList();
        boolean exit = false;

        System.out.println("Welcome to the Shape Management System!");

        // Main loop for the menu
        while (!exit) {
            System.out.println("\n--- Menu ---");
            System.out.println("1: Add a shape");
            System.out.println("2: Remove a shape by position");
            System.out.println("3: Get shape information by position");
            System.out.println("4: Display area and perimeter by position");
            System.out.println("5: Display all shapes");
            System.out.println("6: Translate all shapes");
            System.out.println("7: Scale all shapes");
            System.out.println("0: Exit");
            System.out.print("Please choose an option: ");

            int choice = scanner.nextInt();

            // Switch statement to handle user choices
            switch (choice) {
                case 1:
                    // Adding a shape (Hardcoded example for demonstration)
                    // In a real scenario, you can ask the user which shape to add and its specific values
                    System.out.println("Adding a default Rectangle, Square, Circle, and Triangle for testing...");
                    shapeList.addShape(new Rectangle(new Coordinates(10, 10), 5, 8));
                    shapeList.addShape(new Square(new Coordinates(0, 0), 4));
                    shapeList.addShape(new Circle(new Coordinates(5, 5), 3));
                    shapeList.addShape(new Triangle(new Coordinates(0, 0), new Coordinates(3, 0), new Coordinates(0, 4)));
                    break;
                case 2:
                    System.out.print("Enter the position to remove: ");
                    int removePos = scanner.nextInt();
                    shapeList.removeShape(removePos);
                    break;
                case 3:
                    System.out.print("Enter the position to get info: ");
                    int infoPos = scanner.nextInt();
                    Shape s1 = shapeList.getShape(infoPos);
                    if (s1 != null) {
                        System.out.println(s1.display());
                    }
                    break;
                case 4:
                    System.out.print("Enter the position for area and perimeter: ");
                    int calcPos = scanner.nextInt();
                    Shape s2 = shapeList.getShape(calcPos);
                    if (s2 != null) {
                        System.out.println("Area: " + String.format("%.2f", s2.getArea()));
                        System.out.println("Perimeter: " + String.format("%.2f", s2.getPerimeter()));
                    }
                    break;
                case 5:
                    shapeList.display();
                    break;
                case 6:
                    System.out.print("Enter dx for translation: ");
                    int dx = scanner.nextInt();
                    System.out.print("Enter dy for translation: ");
                    int dy = scanner.nextInt();
                    shapeList.translateShapes(dx, dy);
                    break;
                case 7:
                    System.out.print("Enter scale factor: ");
                    int factor = scanner.nextInt();
                    System.out.print("Enter true for multiplication, false for division: ");
                    boolean sign = scanner.nextBoolean();
                    shapeList.scale(factor, sign);
                    break;
                case 0:
                    exit = true;
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        // Closing the scanner to prevent memory leaks
        scanner.close();
    }
}