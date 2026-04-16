import java.util.*;
public class ArraySum {
    public  static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("array elements are :");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
int sum=0;
        for(int i=0;i<arr.length;i++)
        {
          sum+=arr[i];
        }
        System.out.println("sum of all elements "+sum);
    }

}
