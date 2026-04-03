package com.engineeringdigest.javaInOneVideo;

import java.util.Scanner;

public class CHW_Ch1_PS {
    public static void main (String[] args){
         // Question1
        int a = 4;
        int b = 8;
        int c = 90;
        int sum = a+b+c;
        System.out.println(sum);

        //Question 2
        float subject1 = 45;
        float subject2 = 67;
        float subject3 = 78;
        float cgpa = (subject1+subject2+subject3)/30;
        System.out.println(cgpa);

        //Question3
       System.out.println("what is your name;");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("Hello" + name + "have  a  good day!");

        //Question4
       float kilometer1 = 67;
        float kilometer2 = 68;
        Double Miles = (kilometer1+kilometer2)/1.6;
        System.out.println(Miles);

        //Question5
        //System.out.println("Enter your number");
        //Scanner sc = new Scanner(System.in);
        //System.out.println(sc.hasNextInt());




    }
}
