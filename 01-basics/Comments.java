/**
 * W3Schools Java Tutorial: Java Comments
 */
public class Comments {
    public static void main(String[] args) {
        // 1. Single-line comment example
        // Single-line comments start with two forward slashes (//)
        int x = 5; // This is an inline comment explaining x
        System.out.println("Single line comment demo: x = " + x);

        /*
         * 2. Multi-line comment example
         * Any text between /* and * / will be ignored by Java.
         * Useful for making large notes or temporarily commenting out code blocks.
         */
        int y = 10;
        System.out.println("Multi-line comment demo: y = " + y);

        /**
         * 3. Documentation comment (Javadoc)
         * Starts with /** and ends with * /
         * Used to generate API documentation with the javadoc tool.
         */
        System.out.println("Sum = " + (x + y));
    }
}
