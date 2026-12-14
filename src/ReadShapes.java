import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To create a class that will read from a file and produce a arraylist of Polygons
 */
public class ReadShapes {
    //Attributes
    private final ArrayList<Polygon> shapes;

    //Constructors
    public ReadShapes() {
        this.shapes = new ArrayList<>();
    }

    //methods
    /**
     * A method that reads from a file and creates a list of polygons
     * @param file The file to be read from
     * @throws FileNotFoundException If that file can't be found
     */
    public void readFromFile(String file) throws FileNotFoundException{
        //Create a scanner to read from the file
        Scanner fileInput = new Scanner(new File(file));

        //runs while fileInput has stuff in it
        while (fileInput.hasNextInt()) {
            //Store the vertex count
            int vertexCount = fileInput.nextInt();

            //Check if there are less than 3 vertices
            if (vertexCount < 3) {
                for (int i = 0; i < vertexCount; i++) { //Skips over shapes that don't have at least 3 vertices
                    fileInput.nextDouble(); fileInput.nextDouble(); //skips over the irrelevant points
                }
                //Checks to make sure the vertex count isn't zero
                if (vertexCount == 0) {
                    break; //Program finished
                }
            }
            else { //There are more than 2 vertices
                //Create a new Polygon object to be added
                Polygon pTemp = new Polygon();

                //run through all the vertices in the file
                for (int i = 0; i < vertexCount; i++) {
                    //Store the x value
                    double tempX = fileInput.nextDouble();
                    //Store the y value
                    double tempY = fileInput.nextDouble();

                    //add the new vertex to pTemp
                    pTemp.addVertex(new Vertex(tempX, tempY));
                }

                //Add the new polygon to our arraylist of polygons
                shapes.add(pTemp);
            }
        }

        //Close the scanner
        fileInput.close();
    }

    /**
     * A simple getter for the arrayList of shapes
     * @return The arrayList of Shapes
     */
    public ArrayList<Polygon> getShapes() {
        return new ArrayList<>(shapes); //protects the original arraylist
    }
}
