public class AssignmentOperator{
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        int c = 30;

        a += 10;
        System.out.println("After addition assignment: " + a); // Output: 20
        a += b; // Equivalent to a = a + b
        System.out.println("After addition assignment: " + a); // Output: 30

        a -= 10;
        c -= 10;
        System.out.println("After subtraction assignment: " + a); // Output: 20
        System.out.println("After subtraction assignment: " + c); // Output: 20
        a -= b; // Equivalent to a = a - b
        System.out.println("After subtraction assignment: " + a); // Output: 10

        a *= 10;
        System.out.println("After multiplication assignment: " + a); // Output: 100
        a *= b; // Equivalent to a = a * b
        System.out.println("After multiplication assignment: " + a); // Output: 200

        a /= 10;
        System.out.println("After division assignment: " + a); // Output: 20
        a /= b; // Equivalent to a = a / b
        System.out.println("After division assignment: " + a); // Output: 10

        a %= 10;
        System.out.println("After modulus assignment: " + a); // Output: 0
        a %= b; // Equivalent to a = a % b
        System.out.println("After modulus assignment: " + a); // Output: 10
    }
}