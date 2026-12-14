import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Carter Jorgensen
 * Date: 12 / 14 / 2026
 * Purpose: To test the Vertex Class
 */
class VertexTest {

    /**
     * A simple method to test the functionality of getxPosition()
     */
    @Test
    void getxPosition() {
        //Create Two Vertex Objects
        Vertex v1 = new Vertex(1,4);
        Vertex v2 = new Vertex(3,4);

        //Assert Equal time
        assertEquals(1, v1.getxPosition());
        assertEquals(3, v2.getxPosition());
    }

    /**
     * A simple method to test the functionality of getyPosition
     */
    @Test
    void getyPosition() {
        //Create Two Vertex Objects
        Vertex v1 = new Vertex(1,4);
        Vertex v2 = new Vertex(3,4);

        //Assert Equal time
        assertEquals(4, v1.getyPosition());
        assertEquals(4, v2.getyPosition());
    }

    /**
     * A method to test the functionality of the rotate() method
     */
    @Test
    void rotate() {
        //Create Two Vertex Objects
        Vertex v1 = new Vertex(1,4);
        Vertex v2 = new Vertex(3,4);

        //rotate the points
        Vertex v3 = v1.rotate(30.0);
        Vertex v4 = v2.rotate(45.0);

        //For purposes of rounding to 3 decimal places
        DecimalFormat df = new DecimalFormat("#.###");

        //Assert equals time
        assertNotEquals(v3, v1);
        assertNotEquals(v4, v2);
        //testing v3
        assertEquals("-1.134", df.format(v3.getxPosition()));
        assertEquals("3.964", df.format(v3.getyPosition()));
        //Testing v4
        assertEquals("-0.707", df.format(v4.getxPosition()));
        assertEquals("4.95", df.format(v4.getyPosition()));
    }
}