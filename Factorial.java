import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int f=1;
        System.out.println("Enter the limit:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){ //i=1 2 6 24 120
            f=f*i;
        }
        System.out.println("The factorial of " +n+ " is:"+f);
    }
    
}
