import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<String>();
        a.add("Siwakorn");
        a.add("Potithong");
        String s = a.get(0) + " " + a.get(1);
        System.out.println(s);

    }
}