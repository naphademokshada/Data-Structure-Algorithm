//Function Overloading - to calculate sum of numbers with datatypes

public class FunctionCalculatesum1{
    //Func to calculate sum of 2 nums
    public static int sum(int a, int b){
        return a + b;
    }
    //Func to calculate sum of 3 nums
    public static float sum(float a, float  b){
        return a+b;
    }
    public static void main(String args[]){
   System.out.println(sum(3,5));
   System.out.println(sum(1.0f,4.6f));
    }
}