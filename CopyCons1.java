public class CopyCons1 {
    public static void main(String[] args) {
        Comp r=new Comp();
        System.out.println(r.Str());

        Comp r1=new Comp(5,7);
        System.out.println(r1.Str());

        Comp r2=new Comp(r1);
        System.out.println(r1.Str());
        
    }
}
class Comp{
    private int real,img;
    public Comp(){
        real=3;
        img=2;
    }
    public Comp(int x,int y){
        this.real=x;
        this.img=y;
    }
    public Comp(Comp r1){
        real=r1.real;
        img=r1.img;
    }
    public String Str(){
        return "("+real+"+"+img+"i)";
    }

}