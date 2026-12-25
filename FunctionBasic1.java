//Function to written with parameters 

import java.util.*;
public class FunctionBasic1{

    public static int calculatesum(int a, int b){ //parameters or formal parameters
    int sum = a+b;
    return sum;

    }
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter First Number:");
    int a = sc.nextInt();
    System.out.println("Enter Second Number:");
    int b = sc.nextInt();
    
    int sum = calculatesum(a,b); // arguments or actualy parameters
    System.out.println("Sum is:" + sum);
    }
}