/* In a program, input 3 numbers: A, B and C. You have to output the average of
these 3 numbers.
(Hint: Average of N numbers is sum of those numbers divided byn N)
*/
import java.util.*;
public class VariableQA1{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
     
    System.out.println("Enter First Number:");
    int a = sc.nextInt();
    System.out.println("Enter Second Number:");
    int b = sc.nextInt();
    System.out.println("Enter Third Number:");
    int c = sc.nextInt();

    int average = a+b+c/3;
    System.out.println("Average is :" +average);

    }
}

