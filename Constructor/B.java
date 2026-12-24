 package Constructor;


public class A{
    int a; double b; String c;
    private A(){
        a= 10;
        b= 20.5;
        c= "Jitendra";
        System.out.println(a+" "+b+" "+c);
    }
}
    class B{
    public static void main(String[] args) {
        A r= new A();
    }
}
 
