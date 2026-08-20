/**
 * W3Schools Java Tutorial: Java Wrapper Classes
 * Wrapper classes provide a way to use primitive data types (int, boolean, etc..) as objects.
 *
 * Primitive Type -> Wrapper Class:
 * byte           -> Byte
 * short          -> Short
 * int            -> Integer
 * long           -> Long
 * float          -> Float
 * double         -> Double
 * boolean        -> Boolean
 * char           -> Character
 */
public class WrapperClasses {
    public static void main(String[] args) {
        // 1. Creating Wrapper Objects
        Integer myInt = 5;
        Double myDouble = 5.99;
        Character myChar = 'A';
        Boolean myBool = true;

        System.out.println("Integer: " + myInt);
        System.out.println("Double: " + myDouble);
        System.out.println("Character: " + myChar);
        System.out.println("Boolean: " + myBool);

        // 2. Getting values back (Unboxing)
        System.out.println("intValue(): " + myInt.intValue());
        System.out.println("doubleValue(): " + myDouble.doubleValue());
        System.out.println("charValue(): " + myChar.charValue());

        // 3. Converting Wrapper Objects to Strings using toString()
        String myString = myInt.toString();
        System.out.println("String representation length: " + myString.length());

        // 4. Parsing Strings into Primitive Types
        int parsedInt = Integer.parseInt("12345");
        double parsedDouble = Double.parseDouble("99.95");
        boolean parsedBool = Boolean.parseBoolean("true");

        System.out.println("Parsed int: " + (parsedInt + 5)); // 12350 (numeric math)
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Parsed boolean: " + parsedBool);
    }
}
