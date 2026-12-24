/* In a program, input the side of a square. You have to output the area of the
square.
(Hint: area of a square is (side x side))
*/

import java.util.*;
public class VariableQA2{
    public static void main(String args[]){
      Scanner sc = new Scanner(System.in);

      int a = sc.nextInt();
      int b = sc.nextInt();

      int areaofsquare = a * b;
      System.out.println("Area Of Square:" +areaofsquare);

    }
}