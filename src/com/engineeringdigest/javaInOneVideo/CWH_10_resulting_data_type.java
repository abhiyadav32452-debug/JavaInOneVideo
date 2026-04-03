package com.engineeringdigest.javaInOneVideo;

public class CWH_10_resulting_data_type {
    public static void main(String[] args) {
       // byte x = 5;
        // int y = 6;
        //short z = 8;
        // int a = p+g;
       // float b = 6.54f + x;

        // Increment an decrement Operators
        int i = 56;
        // int b = i++; // first b is assigned i (56) then i is incremented
        int j = 67;
        int c = ++j;
        // first j is incremented then c is assigned j (68)
        System.out.println(i++);
        System.out.println(i);
        System.out.println(++i);
        System.out.println(i);

        int y = 7;

        int x = ++y*8;
        System.out.println(x);

        char ch = 'a';
        System.out.println(++ch);

    }
}
