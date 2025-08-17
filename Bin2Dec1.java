import java.util.*;
import java.util.Scanner;
public class Bin2Dec1 {

    public static int be2de(int n){

        int decimal=0,power=0;
        while(n!=0){
            //int decimal=0,power=0;
            int rem=n%10;
            decimal+=rem*Math.pow(2,power);
            n=n/10;
            power++;

            //System.out.print(rem);
            //n/=10;
           
        }return decimal;

        /*for(int i=0;i<=n.length();i++){
            int add=rem*2^i;
            add+=rem;

        }
        return add;
        */
    }
    public static void main(String[] args) {
        //1101---13--12  n%2  n/=2
        //\
        Scanner sc=new Scanner(System.in);
        System.out.println("enter Binary no.");
        int n=sc.nextInt();
        System.out.print("The decimal no. is:"+be2de(n));
       // be2de(n);

    }
}

   