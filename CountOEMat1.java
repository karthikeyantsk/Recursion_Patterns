public class CountOEMat1 {
    public static void main(String[] args) {
        int a[][]={{1,3},{3,4}};
        int rows=a.length;
        int cols=a[0].length;
        int oddc=0,evenc=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(a[i][j]%2==0){
                    evenc++;
                }else{
                    oddc++;
                }
            }
            //System.out.println();
        }
        System.out.println("odd count:"+oddc);
        System.out.println("even count:"+evenc);
    }
}
