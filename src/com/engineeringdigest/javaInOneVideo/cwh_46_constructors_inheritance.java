package com.engineeringdigest.javaInOneVideo;
class Animal{
    Animal(){
        System.out.println("Mai ek constructor ");
    }
    public int x;
    public int getX() {
        return x;
    }
    public void setX(int x){
        this.x = x;
    }
}
class Derived1 extends Animal{
    public int y;
    public int getY() {
        return y;
    }
    public void setY(int y){
        this.y = y;
    }
}
public class cwh_46_constructors_inheritance {
    public static void main(String[] args) {
        Animal A = new Animal();
        Derived d = new Derived();
    }
}
