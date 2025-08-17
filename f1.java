import java.io.File;
import java.util.Scanner;

public class f1 {
   public static void main(String[] args) {

       try {
           // Create a File object with the correct path to the file
           File f = new File("C:\\filesample\\f1sample.txt");

           // Create a Scanner object to read from the file
           Scanner sc = new Scanner(f);

           // Read each line of the file and print it to the console
           while (sc.hasNextLine()) {
               System.out.println(sc.nextLine());
           }

           // Close the Scanner object to release resources
           sc.close();  // Close the Scanner after the loop

       } catch (Exception e) {
           System.out.println("Error: " + e.getMessage());  // Provide more informative error message
       }
   }
}
