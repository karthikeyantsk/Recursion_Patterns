import java.util.Scanner;

public class CountOE{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] a=new int[5][5];
        System.out.println("Enter rows of matrix: ");
        int r=sc.nextInt();
        System.out.println("Enter cols of matrix:");
        int c=sc.nextInt();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.println("Enter values:");
                a[i][j]=sc.nextInt();


            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        
    }

}