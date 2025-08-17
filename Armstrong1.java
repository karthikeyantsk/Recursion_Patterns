import java.util.Scanner;
public class Armstrong1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int temp=n;
        int a,b,c,result;//123

        c=temp%10;//3
        temp/=10;//12

        b=temp%10;//2
        temp/=10;//1

        a=temp%10;//1
    
        result=(a*a*a)+(b*b*b)+(c*c*c);
        if(result==n){
            System.out.println(n+" is an Armstrong number");
        }
        else{
            System.out.println(n+" is not an Armstrong number");
        }

    }
}
