package com.engineeringdigest.javaInOneVideo;
import java.util.Scanner;
public class cwh_19_ch_ps {
    public static void main(String[] args) {
        //  Questions 2
        //      byte m1,m2,m3;
        //    Scanner sc = new Scanner(System.in);
        //  System.out.println("Enter your marks in physics");
        // m1 = sc.nextByte();
        //System.out.println("Enter your marks in chemistry");
        //m2 = sc.nextByte();
        //System.out.println("Enter your marks in Mathematics");
        //m3 = sc.nextByte();
        //float avg = (m1+m2+m3)/3.0f;
        //System.out.println("Overall percentage is:" + avg);
        //if(avg>=40 && m1>=33 && m3>=33){
        //  System.out.println("Congratualtions you have been promoted");

        // }

        // }
//}
//Questions 3
  /* float tax = 0;
   flaot income = 3.3f;
   if(tax<2.5){
       tax = tax +0;
   }
   if(tax>2.5f && tax < 5f){
       tax =  tax + 0(income - 2.5f);
   }
   else if(tax>5f && tax < 5f){
       tax = tax + 0.05f * (income - 2.5f);
   }*/

//  Question 4;

       // Scanner sc = new Scanner(System.in);
       // int day = sc.nextInt();

      //  switch (day) {

        //    case 1 -> System.out.println("Monday");
          //  case 2 -> System.out.println("Tuesday");
            //case 3 -> System.out.println("Wendesday");
            //case 4 -> System.out.println("Thursday");



   // }

    //Question 6
        Scanner sc = new Scanner(System.in);
        String website = sc.next();
        if(website.endsWith(".org")){
            System.out.println("This is an organizational website");
        }
        else if(website.endsWith(".com")){
            System.out.println("This is an Commercial website");
        }
        else if(website.endsWith(".in")){
            System.out.println("This is an Indian website ");
        }

}
}
