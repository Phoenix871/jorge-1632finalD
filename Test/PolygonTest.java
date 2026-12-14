import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Carter Jorgensen
 * Date: 12 / 14 / 2026
 * Purpose: Test the Polygon class
 */
class PolygonTest {

    /**
     * A method to test the getPoints() method
     */
    @Test
    void getPoints() {
        //Create a Polygon
        Polygon p = new Polygon();
        p.addVertex(new Vertex(1,2));
        p.addVertex(new Vertex(3,4));
        p.addVertex(new Vertex(-3,-3));

        //Create an Arraylist that contains the same points
        ArrayList<Vertex> aV = new ArrayList<>();
        aV.add(new Vertex(1,2));
        aV.add(new Vertex(3,4));
        aV.add(new Vertex(-3,-3));

        //Testing time
        for (int i = 0; i < 3; i++) {
            assertEquals(aV.get(i).getxPosition(), p.getPoints().get(i).getxPosition());
            assertEquals(aV.get(i).getyPosition(), p.getPoints().get(i).getyPosition());
        }
    }

    /**
     * A method to test the addVertex() method
     */
    @Test
    void addVertex() {
        //Create a Polygon
        Polygon p = new Polygon();
        p.addVertex(new Vertex(1,2));
        p.addVertex(new Vertex(3,4));
        p.addVertex(new Vertex(-3,-3));

        //Test points
        assertEquals(3, p.getPoints().size());

        //Add new point
        p.addVertex(new Vertex(2,4));

        //Test again
        assertEquals(4, p.getPoints().size());
        assertEquals(2, p.getPoints().get(3).getxPosition());
        assertEquals(4, p.getPoints().get(3).getyPosition());
    }

    /**
     * A method to test the removeVertex() method
     */
    @Test
    void removeVertex() {
        //Create a Polygon
        Polygon p = new Polygon();
        Vertex v1 = new Vertex(1,2);
        p.addVertex(v1);
        p.addVertex(new Vertex(3,4));
        p.addVertex(new Vertex(-3,-3));

        //Test points
        assertEquals(3, p.getPoints().size());

        //remove point
        p.removeVertex(v1);

        //Test again
        assertEquals(2, p.getPoints().size());
        assertNotEquals(1, p.getPoints().getFirst().getxPosition());
    }

    /**
     * A method to test the rotateShape() method
     */
    @Test
    void rotateShape() {
        //Create a Polygon
        Polygon p = new Polygon();
        Vertex v1 = new Vertex(1,2);
        p.addVertex(v1);
        p.addVertex(new Vertex(3,4));
        p.addVertex(new Vertex(-3,-3));

        //Make a rotated polygon
        Polygon p2 = p.rotateShape(32.0);

        //Assert not equal
        assertNotEquals(p2,p);
    }

    /**
     * A method to test the findMaxAndMin() method
     */
    @Test
    void findMaxAndMin() {
        //Create a Polygon
        Polygon p = new Polygon();
        Vertex v1 = new Vertex(-3,5);
        p.addVertex(v1);
        p.addVertex(new Vertex(7,9));
        p.addVertex(new Vertex(17,5));

        //Finds the max and min
        double[] maxAndMin = p.findMaxAndMin();

        //Assert equals time
        assertEquals(17.0, maxAndMin[0]);
        assertEquals(-3.0, maxAndMin[1]);
        assertEquals(9.0, maxAndMin[2]);
        assertEquals(5.0, maxAndMin[3]);
    }
}