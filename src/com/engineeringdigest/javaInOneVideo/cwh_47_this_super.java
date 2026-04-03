package com.engineeringdigest.javaInOneVideo;
class EKClass{
    int a;
    public int getA(){
        return a;
    }

    EKClass(int a){
        this.a = a;
    }
    public int returnone(){
        return 1;
    }
}
class DoClass extends EKClass{
    DoClass(int c){
        super(c);
        System.out.println("I am an constructor");
    }
}
public class cwh_47_this_super {
    public static void main(String[] args) {
        EKClass e = new EKClass(65);
        System.out.println(e.getA());
        DoClass d = new DoClass(5);
        System.out.println(e.getA());

    }
}
