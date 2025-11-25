class Methodoverload{
  int sum(int a,int b){
    return a+b;
  }
  int sum(int a,int b,int c){
    return a+b+c;
  }
  float sum(float a,float b){
    return a+b;
  }
  double sum(double a,double b){
    return a+b;
  }
  float sum(float a,int b){
    return a+b;
  }
public static void main(String[] args){
    Methodoverload obj=new Methodoverload();
    System.out.println("sum of 2 numbers:"+obj.sum(2,3));
    System.out.println("sum of 3 numbers:"+obj.sum(2,3,4));
    System.out.println("sum of 2 numbers:"+obj.sum(2.5,3.5));
    System.out.println("sum of 2 numbers:"+obj.sum(2.5,3.9));
    System.out.println("sum of 2 numbers:"+obj.sum(2.5,3));
}
}

