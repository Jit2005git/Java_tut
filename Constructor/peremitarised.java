package Constructor;
class Main {
    int a;
    String b;
    boolean c;

    // Parameterized Constructor
    Main(int x, String y, boolean z) {
        a = x;
        b = y;
        c = z;
    }

    // Method to display values
    void display() {
        System.out.println("The value of a is: " + a);
        System.out.println("The value of b is: " + b);
        System.out.println("The value of c is: " + c);
    }
}
public class peremitarised {
    public static void main(String[] args) {
     
        // Creating an object
        Main obj = new Main(100, "Jitendra", true);
        

        // Calling display method
        obj.display();
    }
}
