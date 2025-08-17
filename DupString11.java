public class DupString11 {
    public static void main(String[] args) {
    
        //String a[]={"madam"};
        String a="madam";
        System.out.println(a);
        int co=0;
        char in[]=a.toCharArray();
        
        for(int i=0;i<a.length();i++){
            for(int j=i+1;j<a.length();j++){
                if(in[i]==in[j]){
                    System.out.println(in[j]);
                    co++;
                    //System.out.println(co);
                    break;
                    //System.out.println("it has duplicates"+co);
                //}else{
                  //  System.out.println("not dup");
                //}

            }
        }
    }
        }
    }

