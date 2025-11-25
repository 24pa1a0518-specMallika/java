class Parent{
    void eat(){
        System.out.println("parent is eating");
    }
}
class Child extends Parent{
    void play(){
        System.out.println("child is playing");
    }
}
class Singlein{
    public static void main(String[] args){
        Child obj=new Child();
        obj.play();
        obj.eat();
    }
}
