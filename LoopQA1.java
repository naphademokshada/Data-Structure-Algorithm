/*
Write a program that reads a set of integers, and then prints the sum of the
even and odd integers.
*/
import java.util.*;

public class LoopQA1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int number;
        int choice;
        int evenSum =0;
        int oddSum = 0;

        do{
            System.out.println("Enter the Number:");
            number = sc.nextInt();

            if(number % 2 == 0) {
                evenSum += number;
            }
            else {
                oddSum += number;
            }
            System.out.print("Do you want to continue? Press 1 for Yes or 0 for No");
            choice = sc.nextInt();

        } while(choice ==1);
        System.out.println("Sum of even numbers: " +evenSum);
        System.out.println("Sum of Odd numbers: " +oddSum);
    }

}