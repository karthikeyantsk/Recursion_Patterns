import java.util.*;
public class fibo11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=0,n2=1;
        System.out.println("Enter limit:");
        int n=sc.nextInt();
        System.out.println(n1);
        System.out.println(n2);
    
        for(int i=2;i<n;i++){
        int n3=n1+n2;


        n1=n2;
        n2=n3;
        //System.out.println(n1);
        //System.out.println(n2);
        System.out.println(n3);
        }
        //System.out.println("fibo:"+n3);

    }
}
