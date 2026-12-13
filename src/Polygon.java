import java.util.ArrayList;

/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To create a class that will store vertices that make up a shape
 */
public class Polygon {
    //Attributes
    private ArrayList<Vertex> points;

    //Constructors
    /**
     * A default constructor to initialize a Polygon object with no points
     */
    public Polygon() {
        points = new ArrayList<>();
    }

    /**
     * A constructor for Polygon that takes a pre-made list of Vertices
     * @param pts The list of Vertices that shape will have
     */
    public Polygon(ArrayList<Vertex> pts) {
        if (pts == null) { //checks to make sure that pts isn't a null object
            throw new IllegalArgumentException("Set of points can't be null");
        }

        this.points = new ArrayList<>(pts); //helps to protect original arraylist
    }

    //Methods
    /**
     * Simple getter method to return the arraylist of vertices in Polygon
     * @return All the Vertices in Polygon
     */
    public ArrayList<Vertex> getPoints() {
        return new ArrayList<>(points); //helps to protect original arraylist
    }

    /**
     * A method to add a vertex to the Polygon
     * @param v The vertex to be added
     */
    public void addVertex(Vertex v) {
        if (v != null && !points.contains(v)) { //checks to make sure the vertex isn't null and isn't already in the list
            points.add(v);
        }
    }

    /**
     * A method to remove a vertex from Polygon
     * @param v The vertex to be removed
     */
    public void removeVertex(Vertex v) {
        if (points.contains(v) && v != null) { //Checks to make sure the vertex is in points and isn't null
            points.remove(v); //removes vertex
        }
    }

    /**
     * A method that will rotate all points in the shape and return a new Polygon object
     * @param degree The degree at which to rotate
     * @return A new Polygon object
     */
    public Polygon rotateShape(Double degree) {
        if (!points.isEmpty()) { //Checks to make sure that the Polygon has something in it
            ArrayList<Vertex> temp = new ArrayList<>(); //A temp arrayList that will be passed into the constructor

            for (Vertex v : points) { //loops through all vertices
                Vertex tempV = v.rotate(degree); //create a rotated vertex based on Polygons vertex

                temp.add(tempV); //Add it to the list
            }

            return new Polygon(temp); //Returns a new Polygon object
        }
        else { //If the Polygon is empty
            return new Polygon();
        }
    }
}
