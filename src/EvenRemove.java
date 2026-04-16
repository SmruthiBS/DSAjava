import java.util.ArrayList;

public class EvenRemove {
    public static void main(String[] args){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(1);
        list.add(7);
        list.add(2);
        System.out.println("original list");
        System.out.println(list);
        removeEven(list);
        System.out.println("list after removing even");
        System.out.println(list);

    }
    public static void removeEven(ArrayList<Integer>list){
        for(int i=list.size()-1;i>=0;i--){
            if(list.get(i)%2==0)
                list.remove(i);
        }
        }
    }

