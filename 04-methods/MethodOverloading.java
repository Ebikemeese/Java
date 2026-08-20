/**
 * W3Schools Java Tutorial: Java Method Overloading
 * With method overloading, multiple methods can have the same name with different parameters.
 */
public class MethodOverloading {

    // Overloaded method for integers
    static int plusMethod(int x, int y) {
        return x + y;
    }

    // Overloaded method for doubles
    static double plusMethod(double x, double y) {
        return x + y;
    }

    // Overloaded method with 3 parameters
    static int plusMethod(int x, int y, int z) {
        return x + y + z;
    }

    // Overloaded method with String concatenation
    static String plusMethod(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        int myNum1 = plusMethod(8, 5);
        double myNum2 = plusMethod(4.3, 6.26);
        int myNum3 = plusMethod(1, 2, 3);
        String text = plusMethod("Hello ", "World");

        System.out.println("int overloaded plusMethod(8, 5): " + myNum1);
        System.out.println("double overloaded plusMethod(4.3, 6.26): " + myNum2);
        System.out.println("3 params overloaded plusMethod(1, 2, 3): " + myNum3);
        System.out.println("String overloaded plusMethod('Hello ', 'World'): " + text);
    }
}
