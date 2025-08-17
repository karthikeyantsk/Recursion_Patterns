public class EqualMat1 {
    public static void main(String[] args) {
        int a[][]={{1,2},{2,4}};
        int b[][]={{1,2},{2,4}};
        int row1=a.length;
        int col1=a[0].length;
        int row2=b.length;
        int col2=b[0].length;
        //int cols=b.length;
        boolean f=true;

       if(row1!=row2 || col1!=col2){
        System.out.println("mat are not equal");
       }else{
        for(int i=0;i<row1;i++){
            for(int j=0;j<col1;j++){
                if(a[i][j]!=b[i][j]){
                    f=false;
                    break;
                }
            }
        }
                    if(f){
                        System.out.println("mat are equal");
                    }else{
                        System.out.println("mat are not equal");
                    }
            }
        }
    }
