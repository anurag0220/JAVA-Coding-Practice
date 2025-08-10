import java.util.*;
public class ArrayLi {
    public static void main(String args[])
    {
        Scanner in=new Scanner(System.in);
        ArrayList<Integer> al=new ArrayList<>();
        //add new element
        al.add(2);
        al.add(3);
        al.add(4);
        al.add(5);
        System.out.println((al.get(1))); //will print the element at first index that is 3

        //printl with for loop
        for(int i=0;i<al.size();i++)   //size() is an object here
        {
            System.out.print(al.get(i)+" ");   //2 3 4 5
        }
        System.out.println();


        //print the array list directly
        System.out.println(al+" ");     //[2 3 4 5]

        //adding element at some index i
        al.add(1,10);
        System.out.println(al);

        //modifing element at some index i
        al.set(1,5);
        System.out.println(al);

        //remove element from some index i
        al.remove(1);
        System.out.println(al);

        //remove particular element
        al.remove(Integer.valueOf(5));
        System.out.println(al);

        //check element is present or not
        boolean ans=al.contains(Integer.valueOf(5));
        System.out.println(ans);
    }
}
