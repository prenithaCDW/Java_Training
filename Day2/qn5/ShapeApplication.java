package qn5;
import java.util.*;
abstract class Shape{
    abstract double area();
    abstract double perimeter();
}
class Circle extends Shape{
    int r;
    Circle(int r)
    {
        this.r=r;
    }
    /** 
     * area of circle
     */
    double area()
    {
        return (double)Math.PI*r*r;
    }
    /** 
     * perimeter of circle
     */
    double perimeter()
    {
        return (double)2*r*Math.PI;
    }
}
 
class Rectangle extends Shape{
    double length;
    double breadth;
    Rectangle(double length,double breadth)
    {
        this.length=length;
        this.breadth=breadth;
    }
    /** 
     * area of rectangle
     */
    double area()
    {
        return length*breadth;
    }
    /** 
     * perimeter of rectangle
     */
    double perimeter()
    {
         return 2*(length+breadth);
    }
}

class Triangle extends Shape{
    double base;
    double height;
    double hypotenuse;
    Triangle(double base,double height)
    {
        this.base=base;
        this.height=height;
    }
    /** 
     * area of traingle
     */
    double area()
    {
         return 0.5*base*height;
    }
    /** 
     * perimeter of traingle
     */
    double perimeter()
    {
        hypotenuse=Math.hypot(base,height);
         return base+height+hypotenuse;
    }
}
class ShapeApplication {
    static void maxarea(ArrayList<Shape> shapes){
        Double max=Double.MIN_VALUE;
        Shape maxShape=null;
        for(Shape s:shapes){
            double a=s.area();
            if(a>max){
                max=a;
                maxShape=s;
            }
        }
        System.out.printf("The max area value is %.2f of shape %s%n",max,maxShape.getClass().getSimpleName());
    }
   public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Shape> shapes=new ArrayList<>();

        //CIRCLE
        System.out.println("Enter radius of circle: ");
        int r = Integer.parseInt(sc.next());
        Circle circle=new Circle(r);
        System.out.printf("Circle area: %.2f, perimeter: %.2f%n", circle.area(), circle.perimeter());
        shapes.add(circle);

        //RECTANGLE
        System.out.println("Enter length of rectangle: ");
        double length = Double.parseDouble(sc.next());
        System.out.println("Enter breadth of rectangle: ");
        double breadth = Double.parseDouble(sc.next());
        Rectangle rectangle = new Rectangle(length, breadth);
        System.out.printf("Rectangle area: %.2f, perimeter: %.2f%n", rectangle.area(), rectangle.perimeter());
        shapes.add(rectangle);

        //TRIANGLE
        System.out.println("Enter base of triangle: ");
        double base = Double.parseDouble(sc.next());
        System.out.println("Enter height of triangle: ");
        double height = Double.parseDouble(sc.next());
        Triangle triangle = new Triangle(base, height);
        System.out.printf("Triangle area: %.2f, perimeter: %.2f%n", triangle.area(), triangle.perimeter());
        shapes.add(triangle);

        maxarea(shapes);
        sc.close();
   } 
}
