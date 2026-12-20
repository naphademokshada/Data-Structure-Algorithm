public class typeConversion{
    public static void main(String[] args) {
        int a = 10;
        double b = a; // Implicit type conversion (int to double)
        System.out.println(b);
        
        double c = 20.5;
        int d = (int) c; // Explicit type conversion (double to int)
        System.out.println(d);
    }
}