//Swapping two numbers using Function

public class FunctionSwap{
    public static void swap(int a, int b){
        //swap
        int temp = a;
        a = b;
        b = temp;

        System.out.println("Value a=" +a);
        System.out.println("Value b=" +b);
    }
    public static void main(String args[]){
        int a = 5;
        int b = 10;
        swap(a,b);
       /* if we write here it can be og as it 
        System.out.println("Value a=" +a);
        System.out.println("Value b=" +b);
        */

    }
}