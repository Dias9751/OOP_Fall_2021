public class TestSimpleCircle {
    public static  void main(String[] args) {
        SimpleCircle circle1 = new SimpleCircle();
        System.out.println("The area of circle of radius" +
        circle1.radius + "is" + circle1.getArea());
        
        SimpleCircle circle2 = new SimpleCircle(25);
        System.out.println("The area of circle of radius" +
        circle2.radius + "is" + circle2.getArea());

        SimpleCircle circle3 = new SimpleCircle(125);
        System.out.println("The area of circle of radius" +
        circle3.radius + "is" + circle3.getArea());

        circle2.radius = 100;
        System.out.println("The area of circle of radius" +
        circle2.radius + "is" + circle2.getArea());

        circle3.radius = 150;
        System.out.println("The area of circle of radius" +
        circle3.radius + "is" + circle3.getArea());
    }
}
class SimpleCircle{
    double radius;

    SimpleCircle(){
        radius=1;
    }

    SimpleCircle(double newRadius){
        radius = newRadius;
    }

    double getArea(){
        return radius*radius* Math.PI;
    }

    double getPerimetr(){
        return 2*radius*(3.14);
    }

    void setRadius(double newRadius){
        radius = newRadius;
    }
}
