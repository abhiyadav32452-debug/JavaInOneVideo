package com.engineeringdigest.javaInOneVideo;

public class cwh_35_practice_set_methods {
    static void multiplication(int n) {
        for (int i=1;i<=10;i++){
        System.out.format("%d X %d = %d\n", n, i, n * i);
    }
}
    public static void main(String[] args) {
        multiplication(7);
    }
}
class SBDemo {
    public static void main (String[ ] args){
        StringBuffer sb1 = new StringBuffer("hi");
        sb1.append(" hello");
        System.out.println(sb1);

        StringBuffer sb2 = new StringBuffer("java");
        System.out.println(sb2.reverse());
    }
}