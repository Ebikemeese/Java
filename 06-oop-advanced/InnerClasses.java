/**
 * W3Schools Java Tutorial: Java Inner Classes
 * In Java, it is possible to nest classes (a class within a class).
 * The purpose of nested classes is to group classes that belong together, making code more readable and maintainable.
 */
class OuterClass {
    int x = 10;
    private String secret = "Outer Secret Message";

    // 1. Regular Inner Class (non-static)
    class InnerClass {
        int y = 5;

        // An inner class can access attributes and methods of the outer class
        public void accessOuter() {
            System.out.println("Inner class accessing outer x: " + x + ", and outer secret: " + secret);
        }
    }

    // 2. Static Inner Class
    // A static inner class does not have access to the instance members of the outer class.
    static class StaticInnerClass {
        int z = 50;

        public void printStaticMessage() {
            System.out.println("Inside static inner class. z = " + z);
        }
    }
}

public class InnerClasses {
    public static void main(String[] args) {
        // Instantiate Outer Class
        OuterClass myOuter = new OuterClass();

        // Instantiate Inner Class using the Outer Class object
        OuterClass.InnerClass myInner = myOuter.new InnerClass();
        System.out.println("Outer x + Inner y = " + (myOuter.x + myInner.y));
        myInner.accessOuter();

        // Instantiate Static Inner Class (does not require outer class instance)
        OuterClass.StaticInnerClass myStaticInner = new OuterClass.StaticInnerClass();
        myStaticInner.printStaticMessage();
    }
}
