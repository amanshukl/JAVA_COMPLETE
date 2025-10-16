public class operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (b / a));
        System.out.println("Modulus: " + (b % a));

        // Relational Operators
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // Logical Operators
        boolean x = true;
        boolean y = false;
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        // Bitwise Operators
        System.out.println("a & b: " + (a & b));
        System.out.println("a | b: " + (a | b));
        System.out.println("a ^ b: " + (a ^ b));
        System.out.println("~a: " + (~a));
        System.out.println("b << 1: " + (b << 1));
        System.out.println("b >> 1: " + (b >> 1));

        // Assignment Operators
        int c = a; // Simple assignment
        c += 5;    // c = c + 5
        System.out.println("c after += 5: " + c);
        c -= 3;    // c = c - 3
        System.out.println("c after -= 3: " + c);
        c *= 2;    // c = c * 2
        System.out.println("c after *= 2: " + c);
        c /= 4;    // c = c / 4
        System.out.println("c after /= 4: " + c);
    
}
    }