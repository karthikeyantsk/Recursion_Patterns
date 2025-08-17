import java.util.Arrays;
public class ascending1 {
    public static void main(String[] args) {
        int a[]={4,22,17,9,87,12};
        System.out.println("before asc:"+Arrays.toString(a));

        int temp;
        for(int i=0;i<a.length;i++){
            for (int j = i+1; j < a.length; j++) {
                if(a[i]<a[j]){
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
                
            }
        }
      System.out.println("after asc:"+Arrays.toString(a));

    }
}
