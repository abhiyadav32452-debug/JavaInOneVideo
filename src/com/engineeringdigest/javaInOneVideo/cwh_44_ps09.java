package com.engineeringdigest.javaInOneVideo;
class Cylinder{
    private int radius;
    private int height;

    public Cylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    public double surfaceArea(){
        return 2* Math.PI* radius *radius + 2*Math.PI*radius*height;
    }
    public double volume(){
        return Math.PI * radius * radius *height;
    }
}
public class cwh_44_ps09 {
    // QUESTION 1
    public static void main(String[] args) {
       /* Cylinder myCylinder = new Cylinder(Radius:9, Height:12);
        //myCylinder.setHeight(12);
        int h = myCylinder.getHeight();
        System.out.println(h);
       // myCylinder.setRadius(9);
        int r = myCylinder.getRadius();
        System.out.println(r);
        // QUESTION 2
        System.out.println(myCylinder.surfaceArea());
        System.out.println(myCylinder.volume());*/

        //QUSTION 4

    }
}
