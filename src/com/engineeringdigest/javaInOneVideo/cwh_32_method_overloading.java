package com.engineeringdigest.javaInOneVideo;

public class cwh_32_method_overloading {
    static void foo(){
        System.out.println("Good Morning bro!");
    }
    static void foo(int a){
        System.out.println("Good morning" + a+"bro!");
    }
    static void change(int a){
        a = 87;
    }
    static void change2(int[]arr){
        arr[0]= 98;
    }
    static void tellJoke(){
        System.out.println("I invented a new world\n"+ "plagiarism");
    }

    public static void main(String[] args) {
        tellJoke();

       // int [] marks = {67,78,55,33,44,};
        // case 1: changing the integer
        //int x = 45;
        //change(x);
        //System.out.println("The value of x after running change is: " + x);

        //case2 : change the Array
        int [] marks = {67,78,55,33,44,};
        change2(marks);
        System.out.println("the value of x after running change is: " + marks[0]);

// method overloading

        foo();
        foo(3000);

    }
}
