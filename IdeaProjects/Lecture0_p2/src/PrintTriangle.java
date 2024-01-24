

public class PrintTriangle {

	public static void main(String[] args) {
            int s1 = sum(7,7);
            System.out.println(s1);

            hello("Boss");
            int s2 = sum(2,4,5);
            System.out.println(s2);

	}

    public static int sum(int a,int b) {
            return a+b;
    }

    // overloading function
    public static int sum(int a,int b,int c) {
        return a+b+c;
    }

    public static void hello(String name) {
            System.out.println("Sawasdee krub, "+name);

    }
}
