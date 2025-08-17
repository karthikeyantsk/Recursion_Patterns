public class ClassNdObj {
    public static void main(String[] args) {
        Rect r=new Rect();
       //r.l=2;
        //r.w=4;
        r.GetDet(10,4);
        System.out.println("the area:"+r.area());
    }
}

class Rect{
    int l,w;
    protected void GetDet(int x,int y){
        l=x;
        w=y;
    }
    int area(){
        int area=l*w;
        return area;

    }
}