import java.util.ArrayList;

public class MyAlgebra {
    public static void main(String[] args ){
        ArrayList<Shape> shapes = new ArrayList<Shape>();
        shapes.add(new Rectangle(4,5));
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(7,8));
        shapes.add(new Rectangle(5,6));

        //Polymorphism=same code, different action
        for (Shape s : shapes){
            System.out.println(s.getArea());
            if (s instanceof Circle){
                System.out.println(((Circle) s).radius);
            }
        }

    }
}
