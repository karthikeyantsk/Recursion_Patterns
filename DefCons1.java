public class DefCons1 {
    public static void main(String[] args) {
        cons o=new cons();
        System.out.println("area:"+o.area());
        
    }
}
class cons{
    int l,b;
    public cons(){
        System.out.println("Constructor first called!!!");
        l=2;
        b=5;
    }
    int area(){
        int area=l*b;
        return area;
    }
    
}
