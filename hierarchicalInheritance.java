//Hierarchical Level Inheritance

public class hierarchicalInheritance{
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
    void walk(){
        System.out.println("Walks");
    }
    
}
class Fish extends Animal{
    void swim(){
        System.out.println("Fish Swimming");
    }
}

class Bird extends Animal{
    void Fly(){
        System.out.println("Bird Fly");
    }
}




//Derived Class
class Dog extends Mammals{
    String breed;
    int legs;
}

//Derived class

/*class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("Fish Swimming");
    }
}*/