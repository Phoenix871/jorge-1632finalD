/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To Create a class that will run my code
 */
public class Main {
    public static void main(String[] args) {

        //Test for one shape
        Polygon p = new Polygon();
        p.addVertex(new Vertex(10,10));
        p.addVertex(new Vertex(10,20));
        p.addVertex(new Vertex(20,20));
        p.addVertex(new Vertex(20,10));

        //Test for another shape
        Polygon p2 = new Polygon();
        p2.addVertex(new Vertex(-3,5));
        p2.addVertex(new Vertex(7,9));
        p2.addVertex(new Vertex(17,5));

        //Try one unusual shape
        Polygon p3 = new Polygon();
        p3.addVertex(new Vertex(5.23,2.432));
        p3.addVertex(new Vertex(-42.5323123,6.5));
        p3.addVertex(new Vertex(1.23231,3.5));
        p3.addVertex(new Vertex(8.12556,9.66));
        p3.addVertex(new Vertex(6,2));
        p3.addVertex(new Vertex(5,33.3233213));


        WrapShape presentWrapper = new WrapShape();

        presentWrapper.wrap(p);
        presentWrapper.printWrap();

        WrapShape presentWrapper2 = new WrapShape();

        presentWrapper2.wrap(p2);
        presentWrapper2.printWrap();

        WrapShape presentWrapper3 = new WrapShape();

        presentWrapper3.wrap(p3);
        presentWrapper3.printWrap();

        //try rotating the shape p3
        Polygon p4 = p3.rotateShape(24.34);

        WrapShape presentWrapper4 = new WrapShape();

        presentWrapper4.wrap(p4);
        presentWrapper4.printWrap();

    }
}
