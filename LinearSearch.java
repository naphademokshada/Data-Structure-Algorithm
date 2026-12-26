//Linear search

public class LinearSearch{
    public static int linearsearch(int numbers[], int key){
        for (int i=0; i<numbers.length;i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int numbers[] = {2,4,6,8,10,12,14,16};
        //String Menue[] = {"dosa","Chole-Bhature","Samosa"}
        int key = 10;

        int index = linearsearch(numbers, key);
        if(index == -1){
            System.out.println("Key Not Found!!");
        }
        else{
            System.out.println("Key found at index:" + index);
        }
    }
}