import java.util.*;
public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxValue=Integer.MIN_VALUE;
        int num = sc.nextInt();
        for(int i=0;i<num;i++){
            int current=sc.nextInt();
            maxValue=Math.max(maxValue,current);

        }
        System.out.println(maxValue);
    }
}