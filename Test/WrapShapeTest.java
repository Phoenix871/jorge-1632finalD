import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Carter Jorgensen
 * Date: 12 / 14 / 2026
 * Purpose: To test the WrapShape Class
 */
class WrapShapeTest {

    /**
     * A method to test the wrap() method
     */
    @Test
    void wrap() {
        //Create a Polygon
        Polygon p = new Polygon();
        Vertex v1 = new Vertex(-3,5);
        p.addVertex(v1);
        p.addVertex(new Vertex(7,9));
        p.addVertex(new Vertex(17,5));

        //Wrap that polygon
        WrapShape w = new WrapShape();
        w.wrap(p);

        //Testing time
        assertEquals(80.000, w.getMinBox());
        assertEquals(200.000, w.getMaxBox());
    }
}