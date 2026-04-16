import java.io.*;
import java.util.*;
import java.net.*;
class Sender {
    static String e(String s, int k){
        List<StringBuilder> l= new ArrayList<>();
        for(int i=0;i<k;i++) l.add(new StringBuilder(""));
        int r=0;
        boolean down=true;
        for(char c:s.toCharArray()){
            l.get(r).append(c);
            if(r==0){
                down=true;
            }
            else if(r==k-1){
                down=false;
            }
            if(down)r++;
            else r--;
        }
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<k;i++){
            sb.append(l.get(i));
        }
        return sb.toString();
    }
    public static void main(String[] args) throws Exception {
        Socket ss= new Socket("localhost",4000);
        DataOutputStream d= new DataOutputStream(ss.getOutputStream());
        String s= "HelloWorld";
        int k=3;
        String enc=e(s,k);
        System.out.println(enc);
        d.writeUTF(String.valueOf(k));
        d.writeUTF(enc);
        ss.close();
    }
}