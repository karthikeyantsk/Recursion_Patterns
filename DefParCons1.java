public class DefParCons1 {
    public static void main(String[] args) {
        DefCons o=new DefCons();
        System.out.println("Area:"+o.area());

        DefCons ob=new DefCons(2,2);
        System.out.println("Area:"+ob.area());

        DefCons obj=new DefCons(7);
        System.out.println("Area:"+obj.area());
        
    }
}
    class DefCons{
        int len,wid;
        int area(){
           int area=len*wid;
            return area;
            
        }
        
        DefCons(){
            len=5;
            wid=10;
        
        }
        DefCons(int x,int y){
            len=x;
            wid=y;

        }
        DefCons(int z){
            len=wid=z;

        }
        
    }
        
        
        






