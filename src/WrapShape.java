/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To create a class that will handle finding the biggest and smallest wrapping sizes for Polygons
 */
public class WrapShape {
    //Attributes
    private double maxBox;
    private double minBox;
    private static int presentCount = 0;

    //Constructors
    /**
     * A default constructor that initializes the attributes
     */
    public WrapShape() {
        //Sets our attributes to a base level starting point
        this.maxBox = 0;
        this.minBox = Double.MAX_VALUE;

        //A new present is made
        presentCount++;
    }

    //Methods
    public void Wrap(Polygon p) {

    }

    /**
     * A method that prints out the present number, and its max and min size wraping
     */
    public void PrintWrap() {
        System.out.println("Gift " + presentCount);
        System.out.println("Maximum area = " + maxBox);
        System.out.println("Minimum area = " + minBox + "\n");
    }
}
