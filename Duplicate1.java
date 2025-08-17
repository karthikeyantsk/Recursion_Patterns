import java.util.Arrays;
public class Duplicate1 {
    public static void main(String[] args) {
        int a[]={3,5,7,8,7,5,2,3};
        System.out.println("all elements:"+Arrays.toString(a));
        for (int i = 0; i < a.length; i++) {
            for (int j = i+1; j < a.length; j++) {
                if((a[i]==a[j]) && (i!=j)){
                    System.out.println("the dupliacte element is:"+a[j]);
                }else{

                }
                
            }
        }










    }
}
