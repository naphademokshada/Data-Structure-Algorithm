public class ArithmeticOperationsUnary{
    public static void main(String[] args){
        int a = 10;
        int b = ++a; // Pre-increment: a is incremented before assignment
        System.out.println("Pre-increment: " + a); // Output: 11
        System.out.println("Pre-increment: " + b); // Output: 11

        int c = 10; // Post-increment: a is assigned before incrementing
        int d = c++; // Assign the value of c to d
        System.out.println("Post-increment: " + c); // Output: 12
        System.out.println("Post-increment: " + d); // Output: 11
        //System.out.println("Post-increment: " + c); // Output: 11
 

        int e = 10;
        int f = --e; // Pre-decrement: e is decremented before assignment
        System.out.println("Pre-decrement: " + e); // Output: 9
        System.out.println("Pre-decrement: " + f); // Output: 9

        int g = 10; // Post-decrement: g is assigned before decrementing
        int h = g--; // Assign the value of g to h
        System.out.println("Post-decrement: " + g); // Output: 9    
    System.out.println("Post-decrement: " + h); // Output: 10
    
    }
}