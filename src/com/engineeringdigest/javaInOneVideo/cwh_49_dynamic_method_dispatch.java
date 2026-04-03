package com.engineeringdigest.javaInOneVideo;
class phone{
    public void greet(){
        System.out.println("Good Morning");
    }
    public void name(){
        System.out.println("My name is Java");
    }
}
class smartphone extends phone {
    public void swagat(){
        System.out.println("Apaka swagat hai");
    }
    public void name(){
        System.out.println("My name is java in class two");
    }
        }
public class cwh_49_dynamic_method_dispatch {
    public static void main(String[] args) {
     phone obj = new phone();
     obj.name();
    }
}
