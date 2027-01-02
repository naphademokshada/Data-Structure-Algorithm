//Abstract Class

public class abstractclassconstructor{
    public static void main(String args[]){
     Horse h = new Horse();
     h.eat();
     h.walk();
     System.out.println(h.color);

    }
}

abstract class Animal{
    String color;

    Animal() {
        System.out.println("Animal Constructuor Called");
        color = "brown";
    }
    void eat(){
        System.out.println("Animal Eats");
    }
}

class Horse extends Animal{

    void changeColor(){
        color = "darkbrown";
    }

    void walk(){
        System.out.println("Walks on 4 legs");
    }

}
class Chicken extends Animal{
     void changeColor(){
        color = "Yellow";
    }

    void walk(){
        System.out.println("Walks on 2 legs");
    }
}
