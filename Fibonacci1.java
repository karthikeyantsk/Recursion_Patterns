import java.util.Scanner;
public class Fibonacci1 {
    public static void main(String[] args) {
        int a=-1,b=1,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the limit:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            c=a+b;//c=0 1+0=1 1+0=1 1+1=2
            a=b;
            b=c;
            System.out.println(c);
    }

    }


}
