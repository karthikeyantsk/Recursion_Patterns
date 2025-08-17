public class AddMat1 {
    public static void main(String[] args) {
        int a[][]={{1,2},{2,4}};
        int b[][]={{4,5},{6,8}};
        int[][] c=new int[5][5];

        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                c[i][j]=a[i][j]*b[i][j];
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
