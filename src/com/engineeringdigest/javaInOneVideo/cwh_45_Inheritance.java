package com.engineeringdigest.javaInOneVideo;

class base {
    int x;
    public int getX (){
        return x;
    }
    public void setX(int X){
        System.out.println("I am in base & setting X now");
        this.x=x;

    }
    public void print(){
        System.out.println("I am a constructor");
    }
}
class Derived extends base {
    int y;
    public int getY (){
        return y;
    }
    public void setY(int Y){
        this.y=y;
    }
}

public class cwh_45_Inheritance {
    public static void main(String[] args) {
        base b =new base();
        b.setX(4);
        System.out.println(b.getX());
    }
}


