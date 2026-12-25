import java.util.ArrayList;
class setelement{
    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
            //TC=O(n)
        System.out.println(list);
        list.set(2,10);
        System.out.println(list);
    }
}