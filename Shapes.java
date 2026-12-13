public class Shapes {
    public static void main(String args[]){
        Shape[] shapes = new Shape[2];
        Circle c = new Circle(5); 
        Rectangle r = new Rectangle(5, 4); 
        shapes[0] = c; 
        shapes[1] = r;
       for(Shape s: shapes){
            System.out.println(s.area());
       }
    }
}

abstract class Shape{
    abstract double area();
}

class Circle extends Shape{
    double radius;
    final double PIE = 3.14; 

    Circle(float radius){
        this.radius = radius; 
    }

    public double area(){
        return PIE * Math.pow(radius,2);
    }
}

class Rectangle extends Shape{
    double length; 
    double breadth; 
    Rectangle(int length,int breadth){
        this.length = length; 
        this.breadth = breadth; 
    }

    public double area(){
        return length * breadth; 
    }

}