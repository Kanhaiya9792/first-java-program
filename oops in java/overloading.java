public class overloading {
    public static void main(String[] args) {
        Addition obj = new Addition();
        obj.sum();
        obj.sum(10,4);
        obj.sum(1,2,3);
    }
    
}
class Addition{

    void sum(){
        System.out.println("Addition");
    }
    void sum(int a,int b){
        System.out.println("Addition"+(a+b));
    }
     void sum(int a,int b,int c){
        System.out.println("Addition"+(a+b));
    }
}
