// Income tax Calculator

/*
income < 5L
0% tax

income between 5L and 10L
20% tax

income > 10L
30% tax
*/

import java.util.*;

public class incometaxcalculator{
    public static void main(String args[]){
        //int income = 1200000;
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();

        if(income < 500000){
            System.out.println("No tax");
        }
        else if(income >= 500000 && income <= 1000000){
            System.out.println("20% tax");
        }
        else{
            System.out.println("30% tax");
        }
    }
}