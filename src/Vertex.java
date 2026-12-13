/**
 * @author Carter Jorgensen
 * Date: 12 / 12 / 2026
 * Purpose: To create a class that stores "points" on an 2-dimensional graph using the x-axis and y-axix
 */
public class Vertex {
    //Attributes
    private final double xPosition;
    private final double yPosition;

    //Constructors
    /**
     * A Constructor that handles initializing the x position and y position with two given parameters
     * @param x The "points" position on the x-axis
     * @param y The "points" position on the y-axis
     */
    public Vertex(double x, double y) {
        this.xPosition = x;
        this.yPosition = y;
    }

    /**
     * A constructor that handles initializing positions if no input is given,
     * It's private to prevent people from calling the method
     */
    private Vertex() {
        xPosition = 0.0;
        yPosition = 0.0;
    }

    //Methods
    /**
     * A method to get the x position of the point
     * @return The xPosition
     */
    public Double getxPosition() {
        return xPosition;
    }

    /**
     * A method to get the y position of the point
     * @return The yPosition
     */
    public Double getyPosition() {
        return yPosition;
    }
    //Getters for both x and y makes sense but setters don't make sense.
    //Nobody should be able to change a point after it's initialized

    /**
     * A method that returns a new vertex that is rotated according to the degree entered
     * @param degree The degree to rotate a vertex by
     * @return A new rotated Vertex
     */
    public Vertex rotate(Double degree) {
        //Need to convert degree to radians
        double radians = Math.toRadians(degree); //converts our double to radians

        //The new x and y vals, creating using the formula x' = x*cos(rad) - y*sin(rad)
        double newX = (xPosition * Math.cos(radians) - (yPosition * Math.sin(radians))); //created using the formula x' = x*cos(rad) - y*sin(rad)
        double newY = (xPosition * Math.sin(radians) + (yPosition * Math.cos(radians))); //created using the formula y' = x*sin(rad) + y*cos(rad)

        //return a new Vertex based on these new coordinates
        return new Vertex(newX, newY);
    }
}
