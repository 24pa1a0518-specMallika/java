class Box{
    int l,b,h;
    Box(){
        l=b=h=1;
    }
    Box(int s){
        l=b=h=s;
    }
    Box(int l,int b,int h){
        this.l=l;
        this.b=b;
        this.h=h;
    }
    void vol(){
        System.out.println("volume :"+(l*b*h));
    }
}
public class Constructoroverload {
   public static void main(String[] args){
    Box b1=new Box();
    Box b2=new Box(2);
    Box b3=new Box(1,2,3);
    b1.vol();
    b2.vol();
    b3.vol();
   } 
}
