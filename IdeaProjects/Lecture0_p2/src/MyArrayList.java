import java.util.ArrayList;
import java.util.Collections;

public class MyArrayList {
    public static void main(String[] args){
        ArrayList a = new ArrayList();
        a.add(7);
        a.add("Java");

        int s1 = (int)a.get(0);
        String s2 = (String) a.get(1);

        //---------------
        ArrayList<Integer> b = new ArrayList<Integer>();
        b.add(7);
        b.add(8);
        int s3 = b.get(0);

        ArrayList<Integer> c = new ArrayList<Integer>();
        c.add(7);
        c.add(8);
        c.add(1);
        System.out.println(b);

        Collections.sort(c);
        System.out.println(c);
    }
}
