package com.engineeringdigest.javaInOneVideo;

class MyMainEmployee{
    private int  id;
    private String name;
    public MyMainEmployee(){
        id = 45;
        name = "your-Name-Here";
    }
    public String getName() {return name; }
    public void setName(String  n) { this.name = n;}
    public void setId(int i) { this.id = i;}
    public int getId() {return id;}
}


public class cwh_42_constructors   {
    public static void main(String[] args) {
        MyMainEmployee harry = new MyMainEmployee();
        harry.setName("code with harry");
        harry.setId(34);
        System.out.println(harry.getId());
        System.out.println(harry.getName());

    }
}
