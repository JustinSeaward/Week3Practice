package mypoint;

public class TestMyTriangle {
    public static void main (String[] args){

        MyTriangle t1 = new MyTriangle( 0,0, 4,0, 0,3);
        MyTriangle t2 = new MyTriangle(3,0,3,0,-3,0);
        MyTriangle t3 = new MyTriangle(0,4,5,4,0,7);

        // Triangle 1
        System.out.println("My Triangle 1");
        System.out.println(t1);
        System.out.println("Perimeter: " + t1.getPerimeter());
        System.out.println("Triangle type: " + t1.getType());
        System.out.println("\n");

        // Triangle 2
        System.out.println("My Triangle 2");
        System.out.println(t2);
        System.out.println("Perimeter: " + t2.getPerimeter());
        System.out.print("Triangle type: " + t2.getType());
        System.out.println("\n");

        // Triangle 3
        System.out.println("My Triangle 3");
        System.out.println(t3);
        System.out.println("Perimeter: " + t3.getPerimeter());
        System.out.println("Triangle type: " + t3.getType());
    }
}
