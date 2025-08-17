import java.util.Scanner;
public class AutoMorphicno {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int k,temp=0,d=10;
        k=n*n;
        while(temp<n){
            temp=k%d;
            d=d*10;
        }
        if(temp==n){
            System.out.println("It is automporphic no.: "+n);
        }else{
            System.out.println("It is not a automorphic no.:"+n);
        }
    }
}
