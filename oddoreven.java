//number is odd or even

import java.util.*;

public class oddoreven{
    public static void main(String[] args){

        //int num = 22;

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(num % 2 ==0){
            System.out.println(num + "is even number");
        }
        else{
            System.out.println(num + " is odd number");
        }
    }
}