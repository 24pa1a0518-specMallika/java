class parent{
    void eat(){
        System.out.println("parent is eating");
    }
}
class child extends parent{
    void eat(){
        super.eat();
        System.out.println("child is eating");
    }
}
class Super{
    public static void main(String[] args) {
        child c=new child();
        c.eat();
    }
}