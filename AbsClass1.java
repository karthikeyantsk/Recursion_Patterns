abstract class lap{
    void code(){
        System.out.println("you can code it.");
    }
    abstract void cam();
    abstract void game();
}
class lenovo extends lap{
    @Override
    void cam(){
        System.out.println("16mp cam");
    }
    void game(){
        System.out.println("you can play ff");
    }
}
class mac extends lap{
    void cam(){
        System.out.println("32mp cam");
    }
    void game(){
        System.out.println("you can play any games");
    }
    void bt(){
        System.out.println("u can cnt bt");
    }
}

public class AbsClass1 {
    public static void main(String[] args) {
        lenovo o=new lenovo();
        mac os=new mac();
        o.cam();
        o.game();
        o.code();
        
        os.cam();
        os.game();
        os.bt();
        
    }
}
