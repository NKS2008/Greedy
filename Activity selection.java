import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      //int k = sc.nextInt();
      int[] s = new int[n];
      for (int i = 0; i < n; i++)
          s[i] = sc.nextInt();
      int[] e = new int[n];
      for (int i = 0; i < n; i++)
          e[i] = sc.nextInt();
    
      int c = 1;
      int l = e[0];
      for(int i = 1; i < n; i++){
        if(s[i] >= l){
          c++;
          l = e[i];
        }
      }
        System.out.println(c);
    }
}
