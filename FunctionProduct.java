// Find Product of a & b

public class FunctionProduct{

    public static int calculateproduct(int a, int b){
        int product = a*b;
        return product;
    }
    public static void main(String args[]){
       int a = 4;
       int b = 6;
       int product = calculateproduct(a,b);
       System.out.println("Product Of Two Numbers: a* b =" +product);
    }
}