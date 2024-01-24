public class MyArray {
    public static void main(String[] args) {
        int[] scores = new int[3];
        scores[0] = 10;
        scores[1] = 5;
        scores[2] = 7;

        int[][] a = new int[2][3];
        a[0][0] = 20;
        a[0][1] = 10;
        a[0][2] = 70;
        a[1][0] = 5;
        System.out.println(a[0][0]);
        System.out.println(a.length);
        System.out.println(a[0].length);
    }
}
