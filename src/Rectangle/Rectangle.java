// Name:         Jordi Padierna
// Class:        CS 3305/Section W02 (85199)
// Term:         Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   1
// IDE Name:     IntelliJ IDEA

package Rectangle;
/**
 * Rectangle class that models a rectangle with width and height.
 */
public class Rectangle
{
    private double width;
    private double height;

    // Default constructor
    public Rectangle()
    {
        this.width = 1.00;
        this.height = 1.00;
    }

    // Parameterized constructor
    public Rectangle(double width, double height)
    {
        this.width = width;
        this.height = height;
    }

    // Getters
    public double getWidth()
    {
        return width;
    }

    public double getHeight()
    {
        return height;
    }

    // Calculate area
    public double getArea()
    {
        return width * height;
    }

    // Calculate perimeter
    public double getPerimeter()
    {
        return 2 * (width + height);
    }

    // Print rectangle info
    public void printRectangle(String objectName)
    {
        System.out.printf("Rectangle %s is %.1f units wide and %.1f units high.\n",
                objectName, width, height);
    }
}