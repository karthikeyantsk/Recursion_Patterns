public class CountASNVS {
    public static void main(String[] args) {
        StringBuilder s=new StringBuilder("Karthis Fav Name is #kindly_kn");
        System.out.println(s);
        int upp=0,low=0,spa=0,vow=0,sym=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>=65 && s.charAt(i)<=90){
                upp++;
            }
            if(s.charAt(i)>=97 && s.charAt(i)<=122){
                low++;
            }
            if(s.charAt(i)==32){
                spa++;
            }
            if(s.charAt(i)== 'A' || s.charAt(i)=='E' || s.charAt(i)=='I'||s.charAt(i)=='O'||s.charAt(i)=='U'||s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                vow++;
            }
        }
            System.out.println("upper:"+upp);
            System.out.println("lower:"+low);
            System.out.println("space:"+spa);
            System.out.println("vowel:"+vow);
            System.out.println("symbol:"+(s.length()-(upp+low+spa+sym)));

    }
}
