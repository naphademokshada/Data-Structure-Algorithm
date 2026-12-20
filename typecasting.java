public class typecasting {
    public static void main(String[] args) {
        int a = 10;
        double b = a; // Implicit type casting (int to double)
        System.out.println(b);
        
        double c = 9.78;
        int d = (int) c; // Explicit type casting (double to int)
        System.out.println(d);
    }
}