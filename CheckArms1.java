import java.util.*;
public class CheckArms1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("");
        
        int temp,i;
        
        int a,b,c,result;
        
        for(i=100;i<=999;i++){

            temp=i;
            c=temp%10;//3
            temp/=10;//12
    
            b=temp%10;//2
            temp/=10;//1
    
            a=temp%10;//1
        
            result=(a*a*a)+(b*b*b)+(c*c*c);
            if(result==i){
                System.out.println(result+" is an Armstrong number");
            }

        }
    }
}
