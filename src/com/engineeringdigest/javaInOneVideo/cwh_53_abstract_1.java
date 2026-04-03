package com.engineeringdigest.javaInOneVideo;
abstract class Parent2{
    public Parent2(){
        System.out.println("Mai base2 ka constructor hu");
    }
    public void sayHello(){
        System.out.println("Hello");
    }
    abstract public void greet();
    abstract public void greet2();
}

class Child2 extends Parent2 {
    public void greet(){
        System.out.println("Good Morning");
    }
    public void greet2() {
        System.out.println("Good Afternoon");
    }
}
public class cwh_53_abstract_1 {
    public static void main(String[] args) {
        Child2 c = new Child2();
    }
}
