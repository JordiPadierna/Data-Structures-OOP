// Name:         Jordi Padierna
// Class:        CS 3305/Section W02 (85199)
// Term:         Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   1
// IDE Name:     IntelliJ IDEA

package Rectangle;
import java.util.Scanner;

/**
 * Test program for the Rectangle class.
 */
public class TestRectangle
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        // Create default rectangle
        Rectangle myRectangle = new Rectangle();

        // Prompt user for input
        System.out.print("Enter the width for your Rectangle: ");
        double userWidth = input.nextDouble();

        System.out.print("Enter the height for your Rectangle: ");
        double userHeight = input.nextDouble();

        // Create user-defined rectangle
        Rectangle yourRectangle = new Rectangle(userWidth, userHeight);

        // Output for myRectangle
        System.out.println("\nmyRectangle:");
        System.out.println("------------");
        System.out.printf("Width:\t\t %.2f\n", myRectangle.getWidth());
        System.out.printf("Height:\t\t %.2f\n", myRectangle.getHeight());
        System.out.printf("Area:\t\t %.2f\n", myRectangle.getArea());
        System.out.printf("Perimeter:\t %.2f\n\n", myRectangle.getPerimeter());
        myRectangle.printRectangle("myRectangle");

        // Output for yourRectangle
        System.out.println("\nyourRectangle:");
        System.out.println("--------------");
        System.out.printf("Width:\t\t %.2f\n", yourRectangle.getWidth());
        System.out.printf("Height:\t\t %.2f\n", yourRectangle.getHeight());
        System.out.printf("Area:\t\t %.2f\n", yourRectangle.getArea());
        System.out.printf("Perimeter:\t %.2f\n\n", yourRectangle.getPerimeter());
        yourRectangle.printRectangle("yourRectangle");

        // Additional testing
        System.out.println("\n\nTesting method getWidth() on object yourRectangle: " + yourRectangle.getWidth());
        System.out.println("Testing method getHeight() on object yourRectangle: " + yourRectangle.getHeight());
        System.out.println("Testing method getArea() on object yourRectangle: " + yourRectangle.getArea());
        System.out.println("Testing method getPerimeter() on object yourRectangle: " + yourRectangle.getPerimeter());
    }
}
