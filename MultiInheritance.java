// Multi Level Inheritance

public class MultiInheritance{
    public static void main(String args[]){
     Dog dobby = new Dog();
     dobby.eat();
     dobby.legs = 4;
    System.out.println(dobby.legs);
    }
}

//Base class
class Animal {
    String color;

    void eat(){
        System.out.println("Animal Eats");
    }

    void breathe(){
        System.out.println("Animal Breathes");
    }
}

//Derived Class
class Mammals extends Animal{
    int legs;
}

//Derived Class
class Dog extends Mammals{
    String breed;
}

//Derived class

/*class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("Fish Swimming");
    }
}*/