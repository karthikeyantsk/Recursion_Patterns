import java.util.*;
public class Ascendno1 {
    public static void main(String[] args) {

        int x[]={7,3,6,10,4};
        System.out.println("the org array:"+Arrays.toString(x));


        int temp;
       for(int i=0;i<x.length;i++){
        for(int j=i+1;j<x.length;j++){
            if(x[i]>x[j]){
                temp=x[i];
                x[i]=x[j];
                x[j]=temp;

            }
        }
       }
        System.out.println("the ascending order is:"+Arrays.toString(x));
    }
}
