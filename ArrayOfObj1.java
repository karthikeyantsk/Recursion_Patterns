public class ArrayOfObj1 {
    public static void main(String[] args) {
        Stud ob[];
        ob=new Stud[3];
        ob[0]=new Stud(1,"hari");
        ob[1]=new Stud(2,"baskar");
        ob[2]=new Stud(3,"kennedy");

        for(int i=0;i<=ob.length;i++){
            ob[i].assign();
        }
    }
}
class Stud{
    int roll;
    String name;
    Stud(int roll,String name){
        this.roll=roll;
        this.name=name;
    }
    void assign(){
        System.out.println("rollno:"+roll);
        System.out.println("name:"+name);
        System.out.println("---------------");
    }
   


}