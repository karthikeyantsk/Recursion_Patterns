import java.util.Scanner;
public class DynamicArrayDS1 {
 
    public static void main(String[] args) {
        DynArr list=new DynArr();
        Scanner sc=new Scanner(System.in);
    
        while(true){
            System.out.println("1.Insert at end:");
            System.out.println("2.Display");
            System.out.println("3.Insert at specific pos");
            System.out.println("4.Delete at specific pos");
            System.out.println("5.Delete from Begin");
            System.out.println("6.Delete at end");
            System.out.println("7.Insert at begin");
            System.out.println("8.Get a index from list");
            System.out.println("9.Update a value");
            System.out.println("10.search a value in list");
            System.out.println("11.contains a value");
            System.out.println("12.exit");

            System.out.println("Enter your choice:");
            int n=sc.nextInt();
            switch(n){
                case 1:
                System.out.println("Enter ur value:");
                int val=sc.nextInt();
                list.add(val);
                break;

                case 2:
                System.out.println("Display:");
                list.display();
                break;

                case 3:
                System.out.println("Enter the val:");
                val=sc.nextInt();
                System.out.println("ENter the pos:");
                int pos=sc.nextInt();
                list.InsertAtPos(pos,val);
                break;

                case 4:
                System.out.println("Enter the pos:");
                pos=sc.nextInt();
                list.DeleteAtPos(pos);
                break;

                case 5:
                System.out.println("Del at begin");
                list.DelAtBeg();
                break;

                case 6:
                System.out.println("Del at end");
                list.DelAtEnd();
                break;


                case 7:
                System.out.println("Insert at begin");
                System.out.println("Enter the val:");
                val=sc.nextInt();
                list.insertAtBeg(val);
                break;

                case 8:
                System.out.println("Enter index:");
                int ind=sc.nextInt();
                list.GetInd();
                break;
                
                case 9:
                System.out.println("Enter index:");
                ind=sc.nextInt();
                System.out.println("enter value:");
                val=sc.nextInt();
                list.update();
                break;
                
                case 10:
                System.out.println("Enter value:");
                val=sc.nextInt();
                list.Search();
                break;

                case 11:
                System.out.println("Enter value:");
                val=sc.nextInt();
                list.Contains();
                break;

                case 12:
                System.exit(0);
                break;

                default:
                System.out.println("invalid choice:");
                break;

            }
        }
    }
}
class DynArr{
   private int arr[];
   private int size,cap;
   private static final int init=16;
   int val;
   int ind;

   DynArr(){
    size=0;
    arr=new int [init];
    cap=init;
   }

public void add(int val){
    if(size==cap)
        expandCap();
    arr[size]=val;
    size++;
}
private void expandCap(){
    cap=cap*2;
    arr=java.util.Arrays.copyOf(arr,cap);
}

public void display(){
    for(int i=0;i<size;i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
}
public void InsertAtPos(int pos,int val){
    if(size==cap){
        expandCap();
    }
    for(int i=size-1;i>=pos;i--){
        arr[i+1]=arr[i];
    }
    arr[pos]=val;
    size++;
}
public void DeleteAtPos(int pos){
    for(int i=pos+1;i<size;i++){
        arr[i-1]=arr[i];
    }
    size--;
    if(cap<init && cap<3*size){
        ShrinkArr();
    }
}
public void ShrinkArr(){
    cap/=2;
    arr=java.util.Arrays.copyOf(arr,cap);

}
public int length(){
    return size;
}  
public void DelAtBeg(){
    for(int i=1;i<size;i++){
        arr[i-1]=arr[i];
    }size--;

}
public void DelAtEnd(){
    //for(int i=size-1;i>=0;i--){
    //  arr[i-1]=arr[i];
    //}size--;
        for(int i=0;i<=size;i++){
        arr[size-1]=arr[i];
        }size--;

}

public int GetInd(){
    return arr[ind];
}
public void update(){
    arr[ind]=val;
}
public void Search(){
   
    for(int i=0;i<size;i++){
    if(val==i){
        System.out.println("Element searched::it contains");
        //return arr[i];
        System.out.print(arr[i]);

    }else{
        System.out.println("not found");
        //eturn 0;
    }
}
}
public void Contains(){ 
    for(int i=0;i<size;i++){
    if(val==i){
        System.out.println("element contains");
    
}else{
    System.out.println("not contains element");
}
}
}
public void insertAtBeg(int val){
    //for(int i=1;i<=size;i++){
        arr[0]=val;
        size++;
} 

}  