
import java.io.File;
import java.util.Scanner;


public class Filejv1 {
    public static void main(String[] args) {
          
        try{
            File f=new File("C:\\filesample\\f1sample.txt");
              Scanner Sc=new Scanner(f);
            
           

            while(Sc.hasNextLine()){
                System.out.println(Sc.nextLine());
            
            }
            sc.close();
        
        }
        catch(Exception e){
            System.out.println("caught");
        }
 
    

}
}
