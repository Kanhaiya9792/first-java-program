public class overriding {
    public static void main(String[] args) {
        Shape obj = new Circle(r:20.0);
        obj.area();
        Shape obj2 = new Re

    }

    
}
class Shape{
    void area(){}
}
class Circle extends Shape{
    private double r;
    circle(double r){
        this.r = r;
    }
    void area(){
        System.out.println("Area of Circle is"+(22/7.0*r*r));
    }
}


