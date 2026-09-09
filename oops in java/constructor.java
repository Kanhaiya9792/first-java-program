
public class constructor {
    int a;
    float b;
    String c;
    constructor ()
{
    System.out.println("Default");
}  
  constructor (int x){
    a=x;
  }
  constructor(int a, float b){
    this.a = a;
    this.b = b;

  }

  constructor(int a,float b,String c){
    this.a =a;
    this.b = b;
    this.c = c;
  }
  
  public static void main(String[] args) {
      constructor obj1 = new constructor();
      constructor obj2 = new constructor(5);
      System.out.println("inside object2"+"a:"+obj1.a+"b:");
  }
    
}
