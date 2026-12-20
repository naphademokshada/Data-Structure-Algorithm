public class IfElse {
    public static void main(String[] args){

         int age = 15;
         if(age >= 18){
                System.out.println("You are eligible to vote.");
            }
        
        if ( age > 13 && age < 18){
            System.out.println("Teenager Not Eligigle to vote.");
        }

        else {
                System.out.println("You are not eligible to vote.");


         }
    }
}