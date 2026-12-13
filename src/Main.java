/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To Create a class that will run my code
 */
public class Main {
    public static void main(String[] args) {

        //Test this real quick
        Polygon p = new Polygon();
        p.addVertex(new Vertex(10,10));
        p.addVertex(new Vertex(10,20));
        p.addVertex(new Vertex(20,20));
        p.addVertex(new Vertex(20,10));

        WrapShape presentWrapper = new WrapShape();

        presentWrapper.wrap(p);
        presentWrapper.printWrap();


    }
}
