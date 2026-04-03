package com.engineeringdigest.javaInOneVideo;
/*abstract class Pen{
    abstract void write();
    abstract void refill();
    abstract void Nib();
}

class Pencil extends Pen{
    void write(){
        System.out.println("Write");
    }
    void refill(){
        System.out.println("Refill");
    }
    void ChangeNib(){
        System.out.println("Changing the nib");
    }
}
public class cwh_60_ch11ps {
    public static void main(String[] args) {
        Pencil pen = new Fountain pen();
        pen.changeNib();

    }
}*/

class Monkey {
    void Jump(){
        System.out.println("Jumping");
    }
    void bite(){
        System.out.println("Bitting");
    }
}
interface BasicAnimal {
    void eat();
    void sleep();
}

class Human extends Monkey implements BasicAnimal{
    void speak(){
        System.out.println("Hello sir!");
    }

    @Override
    public void eat() {
        System.out.println("Eating");
    }

    @Override
    public void sleep() {
        System.out.println("Sleeping");
    }
}

public class cwh_60_ch11ps {
    public static void main(String[] args) {

        Human harry = new Human();
        harry.sleep();
        harry.eat();

        // QUESTIONS 5

        Monkey m1 = new Human();
        m1.bite();
        // m1.speak(); --> Cannot use speak method because the reference is monkey which does not have speak method

        BasicAnimal lovish = new Human();
      //  lovish.speak();  --> error

        lovish.eat();
        lovish.sleep();

    }
}
