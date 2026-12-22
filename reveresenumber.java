// print reverese number

public class reveresenumber{
    public static void main(String[] args){

        int n =10998;
        
        while( n > 0){
            int lastdigit = n % 10;
            System.out.print(lastdigit);
            n = n/10;
        }
        System.out.println();
    }
}