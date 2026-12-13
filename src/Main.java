import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Carter Jorgensen
 * Date: 12 / 13 / 2026
 * Purpose: To Create a class that will run my code
 */
public class Main {
    public static void main(String[] args) {
        //Create a scanner that represents the users input
        Scanner userInput = new Scanner(System.in);

        //Prompt the user
        System.out.println("Welcome to WrapIt!");
        System.out.println("Please Enter the name of the file whose polygons you would like wrapped: ");

        //Gathers users answer (aka the name of the file or location I should say)
        String fileName = userInput.nextLine();
        //String that 100% works "Files/SampleTest.txt"

        try {
            //Create a new ReadShapes object
            ReadShapes reader = new ReadShapes();

            //Reads the given file
            reader.readFromFile(fileName);

            //Gives the arrayList of polygons gathered
            ArrayList<Polygon> shapes = reader.getShapes();

            System.out.println("The Results: ");
            for (Polygon p : shapes) { //Loops through all polygons in shapes
                //Creates a new WrapShape object
                WrapShape presentWrapper = new WrapShape();

                presentWrapper.wrap(p); //Problem solving method

                presentWrapper.printWrap(); //Prints out results
            }

            userInput.close(); //closes the scanner
        }
        catch (FileNotFoundException e) { //If the file is not found
            System.out.println("ERROR: File could not be found!");
        }

    }
}
