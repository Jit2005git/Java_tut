
package Constructor;

class Main {
    int a;
    String b;
    boolean c;

    // No-Argument Constructor
    Main() {
        a = 50;
        b = "Jit";
        c = false;
    }

    // Method to display values
    void display() {
        System.out.println("The value of a is: " + a);
        System.out.println("The value of b is: " + b);
        System.out.println("The value of c is: " + c);
    }
}

public class DefaultConstructor {
    public static void main(String[] args) {

        // Creating an object
        Main obj = new Main();

        // Calling display method
        obj.display();
    }
}
