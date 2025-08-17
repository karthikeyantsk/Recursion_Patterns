public class Betweenprog {
    public static void main(String[] args) {
        int arr[]={1,5,9,10};
        int x=10;
        for(int i=0;i<arr.length;i++){
            // for(int j=i+1;j<arr.length;j++)
            if(x==arr[i]){
                System.out.println("already present:"+x);
                break;
                
            }
            else if( arr[i]<x && arr[i+1]>x){
                System.out.println(arr[i]+" " +arr[i+1]);
                break;
            }
            // else{
            //     System.out.println(arr[arr.length-1]);
            //     break;
            // }
            // else{
            // System.out.println(arr[arr.length-1]);
            
            // }
            else if(arr[i]>x){
                System.out.println(arr[arr.length-1]+" NULL");
            }
        }
    }
}
