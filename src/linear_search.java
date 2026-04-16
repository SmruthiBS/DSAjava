import java.util.*;
public class linear_search
{
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in) ;
      int size=sc.nextInt();
      int[] arr=new int[size];
      for(int i=0;i<arr.length;i++){
          arr[i]=sc.nextInt();
      }
      int key=sc.nextInt();
      int answer=-1;
      for(int i=0;i<arr.length;i++) {
          if (arr[i] == key) {
              answer = i;
              break;
          }
      }
          System.out.println(answer);
      }

}

