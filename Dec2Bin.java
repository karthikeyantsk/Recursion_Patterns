import java.util.Scanner;
public class Dec2Bin {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter decimal:");
        int n=sc.nextInt();
        System.out.println("Decimal is"+n);
        System.out.println("Binary no. is:");
        d2b.de2bi(n);

        
    }
}
class d2b{
    public static void de2bi(int n){
        int [] a=new int[1000];
        int i=0;

        while(n>0){//6
            a[i]=n%2;  //0
            n=n/2;  //3
            i++;  //1
        }
        for(int j=i-1;j>=0;j--){
            System.out.print(a[j]);
        }

    }
}


