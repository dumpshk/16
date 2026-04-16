
import java.io.*;
import java.net.*;
class Main {
    static String e(String s, int k){
      char mat[][]= new char[k][s.length()];
      int r=0;boolean down=true;int n=s.length();
      for(int i=0;i<n;i++){
          mat[r][i]='*';
          if(r==0) down=true;
          else if(r==k-1) down=false;
          if(down) r++;
          else r--;
      }
      int idx=0;
      for(int i=0;i<k;i++){
          for(int j=0;j<n;j++){
              if(mat[i][j]=='*' && idx<n){
                  mat[i][j]=s.charAt(idx++);
              }
          }
      }
      r=0;down=true;
      StringBuilder sb = new StringBuilder();
      for(int i=0;i<n;i++){
          sb.append(mat[r][i]);
          if(r==0) down=true;
          else if(r==k-1) down=false;
          if(down) r++;
          else r--;
      }
      return sb.toString();
    }
    public static void main(String[] args) throws Exception{
        ServerSocket ss= new ServerSocket(4000);
        Socket soc= ss.accept();
        DataInputStream dd= new DataInputStream(soc.getInputStream());
        int k=Integer.parseInt(dd.readUTF());
        String s=dd.readUTF();
        String dec=e(s,k);
        System.out.println(s);System.out.println(dec);
        
    }
}