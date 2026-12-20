public class elseif{
    public static void main(String args[]){

        int age = 13;

        if(age < 12){
            System.out.println("You are a child.");
        }
        else if(age >= 13 && age <= 19){
            System.out.println("You are a teenager.");
        }
        else{
            System.out.println("You are an adult.");
        }
    }
}