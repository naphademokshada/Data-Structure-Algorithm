//Function Overloading - to calculate sum of numbers with parameters 

public class FunctionCalculatesum{
    //Func to calculate sum of 2 nums
    public static int sum(int a, int b){
        return a + b;
    }
    //Func to calculate sum of 3 nums
    public static int sum(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String args[]){
   System.out.println(sum(3,5));
   System.out.println(sum(1,4,6));
    }
}