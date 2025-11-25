abstract class shape{
    abstract void area();
}
class Rectangle extends shape{
    int len,width;
    Rectangle(int l,int w){
        len=l;
        width=w;
    }
    void area(){
        System.out.println("area is :"+(len*width));
    }
}
class Circle extends shape{
    int radius;
    Circle(int r){
        radius=r;
    }
    void area(){
        System.out.println("area is :"+(3.14*radius*radius));
    }
}
class Triangle extends shape{
    int base,height;
    Triangle(int b,int h){
        base=b;
        height=h;
    }
    void area(){
        System.out.println("area is :"+(0.5*base*height));
    }
}
class Abstract{
    public static void main(String[] args) {
        shape r=new Rectangle(4,5);
        shape c=new Circle(5);
        shape t=new Triangle(4,6);
        r.area();
        c.area();
        t.area();
    }
}