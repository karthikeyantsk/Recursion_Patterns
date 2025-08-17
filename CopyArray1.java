public class CopyArray1 {
    public static void main(String[] args) {
        //int[] arr1;
        int[] arr1=new int[]{1,2,3,4,5};
        //arr1[5]={1,2,3,4};
        int arr2[]=new int[arr1.length];
        

        for(int i=0;i<arr1.length;i++){
            arr2[i]=arr1[i];
        }
        System.out.println("the org array");
        for(int i=0;i<arr1.length;i++){
            
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        System.out.println("the copy array");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }


    }
    
}
