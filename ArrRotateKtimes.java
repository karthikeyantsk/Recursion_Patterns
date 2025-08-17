import java.util.Arrays;

public class ArrRotateKtimes {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int k=4;
        int len=arr.length;
        int[] res=new int[arr.length];
        
        for(int i=0;i<k;i++){//0 1

            for(int j=0;j<len-1;j++){//0 1 2 3
                res[j]=arr[j+1];
            }
            // int[] temp=Arrays.copyOf(res, res.length);
          
            res[len-1]=arr[0];
           
            arr=Arrays.copyOf(res,res.length);

        }
         System.out.println(Arrays.toString(res));
    }
}
