public class Capitalized1 {
    public static void main(String[] args) {
        
        StringBuffer k=new StringBuffer("sHe is mINeHHHHe");
        System.out.println("The orginal string is:"+k);

            if(k.charAt(0)>=97 && k.charAt(0)<=122){
                int d=k.charAt(0)-32;
                k.setCharAt(0,(char)d);
            }
            for (int i = 1; i <k.length(); i++) {
            if(k.charAt(i)==32){
                i++;
                if(k.charAt(i)>=97 && k.charAt(i)<=122){
                    int d=k.charAt(i)-32;
                    k.setCharAt(i,(char)d);
            }
        }else{
            if(k.charAt(i)>=65 && k.charAt(i)<=90){
                int d=k.charAt(i)+32;
                k.setCharAt(i,(char)d);    
        }
    }
    }
    System.out.println("The capitalized is:"+k);

}
}
    
