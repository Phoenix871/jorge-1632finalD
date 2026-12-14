/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To create a class that will handle finding the biggest and smallest wrapping sizes for Polygons
 */
public class WrapShape {
    //Attributes
    private double maxBox;
    private double minBox;
    private static int presentCount = 0; //keeps track of total presents wrapped
    private final int presentNumber; //stores THIS presents number

    //Constructors
    /**
     * A default constructor that initializes the attributes
     */
    public WrapShape() {
        //Sets our attributes to a base level starting point
        this.maxBox = 0;
        this.minBox = Double.POSITIVE_INFINITY;

        //A new present is made
        presentCount++;

        //This presents number, just realized I'm starting to treat this like a Christmas program lol
        this.presentNumber = presentCount;
    }

    //Methods
    /**
     * The method that will 'solve' the problem, will go through each
     * @param p The polygon being solved
     */
    public void wrap(Polygon p) {
        //Run through 90 degrees worth of angles at 0.001 increments
        for (int i = 0; i < 90000; i++) {
            //Rotate the Polygon
            Polygon tempPoly = p.rotateShape(i / 1000.0);

            //finds this polygons max and mins
            double[] maxAndMin = tempPoly.findMaxAndMin();

            //Finds the area of the box
            double boxArea = Math.abs((maxAndMin[0] - maxAndMin[1]) * (maxAndMin[2] - maxAndMin[3]));

            //checks if the box area is bigger or smaller
            if (boxArea > maxBox) {
                maxBox = boxArea;
            }
            if (boxArea < minBox) {
                minBox = boxArea;
            }
        }
    }

    /**
     * A method that prints out the present number, and its max and min size wrapping
     */
    public void printWrap() {
        System.out.println("Gift " + presentNumber);
        System.out.printf("Minimum area = %.3f%n", minBox); //Cuts off the number at three decimal spaces
        System.out.printf("Maximum area = %.3f%n", maxBox); //Ditto ^
    }

    /**
     * Simple getter for max box size
     * @return The max box Size
     */
    public double getMaxBox() {
        return this.maxBox;
    }

    /**
     * Simple getter for min box size
     * @return The minimum box size
     */
    public double getMinBox() {
        return this.minBox;
    }
}
