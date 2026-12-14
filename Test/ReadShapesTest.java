import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Carter Jorgensen
 * Date: 12 / 14 / 2026
 * Purpose: To test the ReadShapes Class
 */
class ReadShapesTest {

    /**
     * A method to test the getShapes() method
     */
    @Test
    void getShapes() {
        //Create A readShapes object
        ReadShapes r = new ReadShapes();

        //read from a file
        try {
            r.readFromFile("Files/SampleTest.txt");
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: FILE NOT FOUND IN 'FILES' FOLDER");
        }

        //testing time
        assertEquals(2, r.getShapes().size());
        assertEquals(-3, r.getShapes().getFirst().getPoints().getFirst().getxPosition());
        assertEquals(10, r.getShapes().getLast().getPoints().getLast().getyPosition());
    }
}