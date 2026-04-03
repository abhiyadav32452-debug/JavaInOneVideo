package com.engineeringdigest.javaInOneVideo;
class janawar {
    void move() {
        System.out.println("Animal is moving");
    }

    void eat() {
        System.out.println("Animal is eating");
    }
}
class dog extends janawar{
     void move(){
        System.out.println("Dog is running");
    }
    void bark(){
        System.out.println("Dog is barking");
    }
}
public class cwh_48_methodoverriding {
    public static void main(String[] args) {
        dog d = new dog();
        d.move();
        d.eat();
        d.bark();
    }
}
