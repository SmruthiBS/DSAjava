import java.util.*;
public class ArrayReverse {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("enter size of the array");
        int n=sc.nextInt();
        int[] arr= new int[n];
        System.out.println("enter the elements of the array");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=n-1;
        while (i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;

        }
        System.out.println("reverse array : ");
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }

    }
}
