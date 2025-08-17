
import java.util.Arrays;

public class Clones {
    public static void main(String[] args) {
        int arr[] = {1,8,3,9};
        int len=arr.length;
        int q=1;
        int s=len-2;
        int l=0;
        int m=arr.length/2;
        int k[]=new int[m];
        int br[]=new int[m];
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
       
        for(int i=0;i<m;i++){
            k[i]=arr[len-q];
            q+=2;
        }
        System.out.println(Arrays.toString(k));
        for(int j=0;j<m;j++){
            // q+=1;
            br[j]=arr[l];
            l+=2;
        }
        System.out.println(Arrays.toString(k));

        int arr2[]=new int[len];
        System.arraycopy(k,0,arr2,0,k.length);
        System.arraycopy(br,0,arr2,k.length,br.length);
        System.out.println(Arrays.toString(arr2));
    }
}


