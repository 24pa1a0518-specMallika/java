class Animal{
    void bark(){
        System.out.println("barking............");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("eating..........");
    }
}
class Mydog extends Dog{
    void weep(){
        System.out.println("weeping.........");
    }
}
class Multilevelin{
    public static void main(String[] args){
        Mydog d=new Mydog();
        d.weep();
        d.eat();
        d.bark();
    }
}