public class MySchool {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.id = 660101;
        s1.name = "Pop";
        s1.score = 0;
        s1.addscore(7);

        Student s2 = new Student();
        s2.id = 660102;
        s2.name = "Toe";
        s2.score = 0;
        s2.addscore(-10);

        System.out.println(s1);
    }
}
